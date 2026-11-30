package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class k5c extends Drawable {
    public final j49 a;
    public int b;
    public final TextPaint c;

    public k5c(TextPaint textPaint) {
        in inVar = new in(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        j49 j49Var = new j49(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = j49Var;
        j49Var.setCallback(inVar);
        j49Var.F(1);
        j49Var.H((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        j49Var.E(true);
        j49Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        j49 j49Var = this.a;
        if (color != i) {
            j49Var.a0 = true;
            j49Var.L(color, "Comp 1");
            j49Var.j();
            j49Var.E(true);
            j49Var.Q(0L);
            this.b = color;
        }
        j49Var.draw(canvas);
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
