package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class bdc extends Drawable {
    public final eb9 a;
    public int b;
    public final TextPaint c;

    public bdc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        eb9 eb9Var = new eb9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = eb9Var;
        eb9Var.setCallback(koVar);
        eb9Var.G(1);
        eb9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        eb9Var.F(true);
        eb9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        eb9 eb9Var = this.a;
        if (color != i) {
            eb9Var.a0 = true;
            eb9Var.M(color, "Comp 1");
            eb9Var.j();
            eb9Var.F(true);
            eb9Var.R(0L);
            this.b = color;
        }
        eb9Var.draw(canvas);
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
