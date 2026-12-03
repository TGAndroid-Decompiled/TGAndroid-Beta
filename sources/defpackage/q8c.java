package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class q8c extends Drawable {
    public final k79 a;
    public int b;
    public final TextPaint c;

    public q8c(TextPaint textPaint) {
        vn vnVar = new vn(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        k79 k79Var = new k79(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = k79Var;
        k79Var.setCallback(vnVar);
        k79Var.G(1);
        k79Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        k79Var.F(true);
        k79Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        k79 k79Var = this.a;
        if (color != i) {
            k79Var.a0 = true;
            k79Var.M(color, "Comp 1");
            k79Var.j();
            k79Var.F(true);
            k79Var.R(0L);
            this.b = color;
        }
        k79Var.draw(canvas);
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
