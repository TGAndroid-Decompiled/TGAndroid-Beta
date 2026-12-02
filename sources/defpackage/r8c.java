package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class r8c extends Drawable {
    public final l79 a;
    public int b;
    public final TextPaint c;

    public r8c(TextPaint textPaint) {
        vn vnVar = new vn(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        l79 l79Var = new l79(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = l79Var;
        l79Var.setCallback(vnVar);
        l79Var.F(1);
        l79Var.H((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        l79Var.E(true);
        l79Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        l79 l79Var = this.a;
        if (color != i) {
            l79Var.a0 = true;
            l79Var.L(color, "Comp 1");
            l79Var.j();
            l79Var.E(true);
            l79Var.Q(0L);
            this.b = color;
        }
        l79Var.draw(canvas);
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
