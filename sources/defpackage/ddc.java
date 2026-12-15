package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class ddc extends Drawable {
    public final gb9 a;
    public int b;
    public final TextPaint c;

    public ddc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        gb9 gb9Var = new gb9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = gb9Var;
        gb9Var.setCallback(koVar);
        gb9Var.G(1);
        gb9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        gb9Var.F(true);
        gb9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        gb9 gb9Var = this.a;
        if (color != i) {
            gb9Var.a0 = true;
            gb9Var.M(color, "Comp 1");
            gb9Var.j();
            gb9Var.F(true);
            gb9Var.R(0L);
            this.b = color;
        }
        gb9Var.draw(canvas);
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
