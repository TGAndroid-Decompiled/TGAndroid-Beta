package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class qnc extends Drawable {
    public final vj9 a;
    public int b;
    public final TextPaint c;

    public qnc(TextPaint textPaint) {
        lp lpVar = new lp(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        vj9 vj9Var = new vj9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = vj9Var;
        vj9Var.setCallback(lpVar);
        vj9Var.G(1);
        vj9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        vj9Var.F(true);
        vj9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        vj9 vj9Var = this.a;
        if (color != i) {
            vj9Var.d0 = true;
            vj9Var.M(color, "Comp 1");
            vj9Var.j();
            vj9Var.F(true);
            vj9Var.R(0L);
            this.b = color;
        }
        vj9Var.draw(canvas);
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
