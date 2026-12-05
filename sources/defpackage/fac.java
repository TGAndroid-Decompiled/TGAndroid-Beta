package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class fac extends Drawable {
    public final u89 a;
    public int b;
    public final TextPaint c;

    public fac(TextPaint textPaint) {
        wn wnVar = new wn(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        u89 u89Var = new u89(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = u89Var;
        u89Var.setCallback(wnVar);
        u89Var.G(1);
        u89Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        u89Var.F(true);
        u89Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        u89 u89Var = this.a;
        if (color != i) {
            u89Var.a0 = true;
            u89Var.M(color, "Comp 1");
            u89Var.j();
            u89Var.F(true);
            u89Var.R(0L);
            this.b = color;
        }
        u89Var.draw(canvas);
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
