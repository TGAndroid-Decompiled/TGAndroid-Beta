package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class u5c extends Drawable {
    public final q49 a;
    public int b;
    public final TextPaint c;

    public u5c(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        q49 q49Var = new q49(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = q49Var;
        q49Var.setCallback(koVar);
        q49Var.F(1);
        q49Var.H((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        q49Var.E(true);
        q49Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        q49 q49Var = this.a;
        if (color != i) {
            q49Var.a0 = true;
            q49Var.L(color, "Comp 1");
            q49Var.j();
            q49Var.E(true);
            q49Var.Q(0L);
            this.b = color;
        }
        q49Var.draw(canvas);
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
