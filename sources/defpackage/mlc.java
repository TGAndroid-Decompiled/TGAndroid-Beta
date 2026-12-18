package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class mlc extends Drawable {
    public final bi9 a;
    public int b;
    public final TextPaint c;

    public mlc(TextPaint textPaint) {
        lo loVar = new lo(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        bi9 bi9Var = new bi9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = bi9Var;
        bi9Var.setCallback(loVar);
        bi9Var.G(1);
        bi9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        bi9Var.F(true);
        bi9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        bi9 bi9Var = this.a;
        if (color != i) {
            bi9Var.d0 = true;
            bi9Var.M(color, "Comp 1");
            bi9Var.j();
            bi9Var.F(true);
            bi9Var.R(0L);
            this.b = color;
        }
        bi9Var.draw(canvas);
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
