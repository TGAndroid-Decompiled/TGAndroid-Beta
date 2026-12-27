package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class u6e extends Drawable {
    public final qj9 a;
    public int b;
    public final TextPaint c;

    public u6e(TextPaint textPaint) {
        jp jpVar = new jp(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        qj9 qj9Var = new qj9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = qj9Var;
        qj9Var.setCallback(jpVar);
        qj9Var.G(1);
        qj9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        qj9Var.F(true);
        qj9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        qj9 qj9Var = this.a;
        if (color != i) {
            qj9Var.d0 = true;
            qj9Var.M(color, "Comp 1");
            qj9Var.j();
            qj9Var.F(true);
            qj9Var.R(0L);
            this.b = color;
        }
        qj9Var.draw(canvas);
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
