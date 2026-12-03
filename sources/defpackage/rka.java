package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import java.util.Random;
public final class rka extends View implements otb {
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
        int measuredWidth = (getMeasuredWidth() / 2) - ol.M(3.0f);
        int M = ol.M(1.0f) + ((ol.M(1.0f) + measuredWidth) * 7);
        j63 j63Var = j63.g;
        float f4 = this.f;
        if (f4 > 0.4f) {
            f = (f4 - 0.4f) / 0.6f;
        } else {
            f = 0.0f;
        }
        float interpolation = j63Var.getInterpolation(f);
        float f5 = (this.n * interpolation) + ((1.0f - interpolation) * this.h);
        canvas.save();
        canvas.translate(0.0f, (-cn9.f(4.0f, getMeasuredHeight(), M)) * f5);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            int M2 = ((ol.M(1.0f) + measuredWidth) * i) + ol.M(f3);
            RectF rectF = ol.P;
            float f6 = M2;
            float f7 = M2 + measuredWidth;
            rectF.set(0.0f, f6, measuredWidth, f7);
            canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), paint2);
            rectF.set(ol.M(1.0f) + measuredWidth, f6, cn9.w(1.0f, measuredWidth, measuredWidth), f7);
            canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), paint2);
            i++;
            f3 = f3;
        }
        float f8 = f3;
        canvas.restore();
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), ol.M(4.0f), this.d);
        canvas.translate(0.0f, getMeasuredHeight() - ol.M(4.0f));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), ol.M(4.0f), this.e);
        canvas.restore();
        float measuredHeight = ((getMeasuredHeight() - ol.M(21.0f)) * f5) + ol.M(f8);
        RectF rectF2 = ol.P;
        rectF2.set(getMeasuredWidth() - ol.M(f8), measuredHeight, getMeasuredWidth(), ol.M(15.0f) + measuredHeight);
        canvas.drawRoundRect(rectF2, ol.M(1.5f), ol.M(1.5f), paint);
        float centerY = rectF2.centerY();
        float M3 = ol.M(0.5f) + measuredWidth;
        rectF2.set(M3 - ol.M(8.0f), centerY - ol.M(f8), M3 + ol.M(8.0f), centerY + ol.M(f8));
        canvas.drawRoundRect(rectF2, ol.M(f8), ol.M(f8), paint);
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
            int i = wtb.gg;
            paint.setColor(lo2.o(wtb.w0(null, i, false), 76));
            this.c.setColor(wtb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
