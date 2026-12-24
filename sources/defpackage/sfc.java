package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class sfc extends Drawable {
    public final cd9 a;
    public int b;
    public final TextPaint c;

    public sfc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        cd9 cd9Var = new cd9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = cd9Var;
        cd9Var.setCallback(koVar);
        cd9Var.G(1);
        cd9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        cd9Var.F(true);
        cd9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        cd9 cd9Var = this.a;
        if (color != i) {
            cd9Var.a0 = true;
            cd9Var.M(color, "Comp 1");
            cd9Var.j();
            cd9Var.F(true);
            cd9Var.R(0L);
            this.b = color;
        }
        cd9Var.draw(canvas);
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
