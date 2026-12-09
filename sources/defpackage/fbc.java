package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class fbc extends Drawable {
    public final ia9 a;
    public int b;
    public final TextPaint c;

    public fbc(TextPaint textPaint) {
        jo joVar = new jo(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        ia9 ia9Var = new ia9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = ia9Var;
        ia9Var.setCallback(joVar);
        ia9Var.G(1);
        ia9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        ia9Var.F(true);
        ia9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        ia9 ia9Var = this.a;
        if (color != i) {
            ia9Var.a0 = true;
            ia9Var.M(color, "Comp 1");
            ia9Var.j();
            ia9Var.F(true);
            ia9Var.R(0L);
            this.b = color;
        }
        ia9Var.draw(canvas);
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
