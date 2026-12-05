package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class v1d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final w1d h;

    public v1d(w1d w1dVar, v1d v1dVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float A;
        float f3;
        this.h = w1dVar;
        this.f = z;
        this.b = f;
        this.a = v1dVar != null ? v1dVar.a : f;
        if (v1dVar != null && !z) {
            uptimeMillis = v1dVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (v1dVar != null && z) {
            f2 = v1dVar.a();
        } else {
            f2 = 0.0f;
        }
        if (v1dVar != null) {
            float f5 = v1dVar.c;
            f4 = tg4.A(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (v1dVar == null) {
            A = w1dVar.P;
        } else {
            float f6 = v1dVar.d;
            A = tg4.A(1.0f, f6, f2, f6);
        }
        this.d = A;
        if (v1dVar == null) {
            f3 = (-pl.O(44.0f)) * 0.1f;
        } else {
            f3 = v1dVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return w1d.T.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
    }

    public final void b(Canvas canvas, Paint paint, String str, float f, int i) {
        float f2;
        float f3;
        float a = a();
        float f4 = 1.0f;
        boolean z = this.f;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        float f5 = this.c;
        float A = tg4.A(f2, f5, a, f5);
        if (A <= 0.0f) {
            return;
        }
        int alpha = paint.getAlpha();
        float measureText = paint.measureText(str);
        canvas.save();
        float d = d() + f;
        float f6 = i;
        float f7 = this.e;
        float f8 = f6 + f7;
        if (z) {
            f3 = pl.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, tg4.A(f3, f7, a, f8));
        if (z) {
            f4 = this.h.P;
        }
        float f9 = this.d;
        float A2 = tg4.A(f4, f9, a, f9);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final v1d c() {
        w1d w1dVar = this.h;
        if (w1dVar.J >= 1.0f) {
            return new v1d(w1dVar, d());
        }
        return new v1d(w1dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (w1d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public v1d(w1d w1dVar, float f) {
        this.h = w1dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public v1d(w1d w1dVar, float f, v1d v1dVar) {
        this.h = w1dVar;
        this.f = v1dVar.f;
        this.b = f;
        this.a = f;
        this.c = v1dVar.c;
        this.d = v1dVar.d;
        this.e = v1dVar.e;
        this.g = v1dVar.g;
    }
}
