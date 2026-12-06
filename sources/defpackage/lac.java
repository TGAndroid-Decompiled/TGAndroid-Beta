package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class lac extends Drawable {
    public final d99 a;
    public int b;
    public final TextPaint c;

    public lac(TextPaint textPaint) {
        bo boVar = new bo(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        d99 d99Var = new d99(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = d99Var;
        d99Var.setCallback(boVar);
        d99Var.G(1);
        d99Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        d99Var.F(true);
        d99Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        d99 d99Var = this.a;
        if (color != i) {
            d99Var.a0 = true;
            d99Var.M(color, "Comp 1");
            d99Var.j();
            d99Var.F(true);
            d99Var.R(0L);
            this.b = color;
        }
        d99Var.draw(canvas);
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
