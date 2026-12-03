package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class h0d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final i0d h;

    public h0d(i0d i0dVar, h0d h0dVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float A;
        float f3;
        this.h = i0dVar;
        this.f = z;
        this.b = f;
        this.a = h0dVar != null ? h0dVar.a : f;
        if (h0dVar != null && !z) {
            uptimeMillis = h0dVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (h0dVar != null && z) {
            f2 = h0dVar.a();
        } else {
            f2 = 0.0f;
        }
        if (h0dVar != null) {
            float f5 = h0dVar.c;
            f4 = ig4.A(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (h0dVar == null) {
            A = i0dVar.P;
        } else {
            float f6 = h0dVar.d;
            A = ig4.A(1.0f, f6, f2, f6);
        }
        this.d = A;
        if (h0dVar == null) {
            f3 = (-ol.O(44.0f)) * 0.1f;
        } else {
            f3 = h0dVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return i0d.T.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float A = ig4.A(f2, f5, a, f5);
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
            f3 = ol.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, ig4.A(f3, f7, a, f8));
        if (z) {
            f4 = this.h.P;
        }
        float f9 = this.d;
        float A2 = ig4.A(f4, f9, a, f9);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final h0d c() {
        i0d i0dVar = this.h;
        if (i0dVar.J >= 1.0f) {
            return new h0d(i0dVar, d());
        }
        return new h0d(i0dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (i0d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public h0d(i0d i0dVar, float f) {
        this.h = i0dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public h0d(i0d i0dVar, float f, h0d h0dVar) {
        this.h = i0dVar;
        this.f = h0dVar.f;
        this.b = f;
        this.a = f;
        this.c = h0dVar.c;
        this.d = h0dVar.d;
        this.e = h0dVar.e;
        this.g = h0dVar.g;
    }
}
