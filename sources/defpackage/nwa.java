package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import java.util.Random;
public final class nwa extends View implements c6c {
    public Random a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public float f;
    public float h;
    public float n;

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        Paint paint = this.c;
        Paint paint2 = this.b;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
        float f3 = 3.0f;
        int measuredWidth = (getMeasuredWidth() / 2) - cm.M(3.0f);
        int M = cm.M(1.0f) + ((cm.M(1.0f) + measuredWidth) * 7);
        i83 i83Var = i83.g;
        float f4 = this.f;
        if (f4 > 0.4f) {
            f = (f4 - 0.4f) / 0.6f;
        } else {
            f = 0.0f;
        }
        float interpolation = i83Var.getInterpolation(f);
        float f5 = (this.n * interpolation) + ((1.0f - interpolation) * this.h);
        canvas.save();
        canvas.translate(0.0f, (-le9.g(4.0f, getMeasuredHeight(), M)) * f5);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            int M2 = ((cm.M(1.0f) + measuredWidth) * i) + cm.M(f3);
            RectF rectF = cm.P;
            float f6 = M2;
            float f7 = M2 + measuredWidth;
            rectF.set(0.0f, f6, measuredWidth, f7);
            canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), paint2);
            rectF.set(cm.M(1.0f) + measuredWidth, f6, le9.w(1.0f, measuredWidth, measuredWidth), f7);
            canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), paint2);
            i++;
            f3 = f3;
        }
        float f8 = f3;
        canvas.restore();
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), cm.M(4.0f), this.d);
        canvas.translate(0.0f, getMeasuredHeight() - cm.M(4.0f));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), cm.M(4.0f), this.e);
        canvas.restore();
        float measuredHeight = ((getMeasuredHeight() - cm.M(21.0f)) * f5) + cm.M(f8);
        RectF rectF2 = cm.P;
        rectF2.set(getMeasuredWidth() - cm.M(f8), measuredHeight, getMeasuredWidth(), cm.M(15.0f) + measuredHeight);
        canvas.drawRoundRect(rectF2, cm.M(1.5f), cm.M(1.5f), paint);
        float centerY = rectF2.centerY();
        float M3 = cm.M(0.5f) + measuredWidth;
        rectF2.set(M3 - cm.M(8.0f), centerY - cm.M(f8), M3 + cm.M(8.0f), centerY + cm.M(f8));
        canvas.drawRoundRect(rectF2, cm.M(f8), cm.M(f8), paint);
        float f9 = this.f + 0.016f;
        this.f = f9;
        if (f9 > 1.0f) {
            this.h = this.n;
            float abs = Math.abs(this.a.nextInt() % 1001) / 1000.0f;
            this.n = abs;
            if (abs > this.h) {
                f2 = abs + 0.3f;
                this.n = f2;
            } else {
                f2 = abs - 0.3f;
                this.n = f2;
            }
            this.n = Math.max(0.0f, Math.min(1.0f, f2));
            this.f = 0.0f;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.b;
            int i = j6c.ag;
            paint.setColor(lq2.o(j6c.v0(null, i, false), 76));
            this.c.setColor(j6c.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
