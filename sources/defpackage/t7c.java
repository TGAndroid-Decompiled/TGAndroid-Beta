package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class t7c extends Drawable {
    public final o69 a;
    public int b;
    public final TextPaint c;

    public t7c(TextPaint textPaint) {
        in inVar = new in(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        o69 o69Var = new o69(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = o69Var;
        o69Var.setCallback(inVar);
        o69Var.F(1);
        o69Var.H((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        o69Var.E(true);
        o69Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        o69 o69Var = this.a;
        if (color != i) {
            o69Var.a0 = true;
            o69Var.L(color, "Comp 1");
            o69Var.j();
            o69Var.E(true);
            o69Var.Q(0L);
            this.b = color;
        }
        o69Var.draw(canvas);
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
