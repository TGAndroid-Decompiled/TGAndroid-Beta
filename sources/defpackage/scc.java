package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class scc extends Drawable {
    public final ab9 a;
    public int b;
    public final TextPaint c;

    public scc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        ab9 ab9Var = new ab9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = ab9Var;
        ab9Var.setCallback(koVar);
        ab9Var.G(1);
        ab9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        ab9Var.F(true);
        ab9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        ab9 ab9Var = this.a;
        if (color != i) {
            ab9Var.a0 = true;
            ab9Var.M(color, "Comp 1");
            ab9Var.j();
            ab9Var.F(true);
            ab9Var.R(0L);
            this.b = color;
        }
        ab9Var.draw(canvas);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
