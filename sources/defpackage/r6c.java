package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class r6c extends Drawable {
    public final p59 a;
    public int b;
    public final TextPaint c;

    public r6c(TextPaint textPaint) {
        jn jnVar = new jn(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        p59 p59Var = new p59(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = p59Var;
        p59Var.setCallback(jnVar);
        p59Var.F(1);
        p59Var.H((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        p59Var.E(true);
        p59Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        p59 p59Var = this.a;
        if (color != i) {
            p59Var.a0 = true;
            p59Var.L(color, "Comp 1");
            p59Var.j();
            p59Var.E(true);
            p59Var.Q(0L);
            this.b = color;
        }
        p59Var.draw(canvas);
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
