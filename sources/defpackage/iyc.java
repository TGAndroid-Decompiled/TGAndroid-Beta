package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class iyc {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final jyc h;

    public iyc(jyc jycVar, iyc iycVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float A;
        float f3;
        this.h = jycVar;
        this.f = z;
        this.b = f;
        this.a = iycVar != null ? iycVar.a : f;
        if (iycVar != null && !z) {
            uptimeMillis = iycVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (iycVar != null && z) {
            f2 = iycVar.a();
        } else {
            f2 = 0.0f;
        }
        if (iycVar != null) {
            float f5 = iycVar.c;
            f4 = se4.A(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (iycVar == null) {
            A = jycVar.P;
        } else {
            float f6 = iycVar.d;
            A = se4.A(1.0f, f6, f2, f6);
        }
        this.d = A;
        if (iycVar == null) {
            f3 = (-hl.O(44.0f)) * 0.1f;
        } else {
            f3 = iycVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return jyc.T.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float A = se4.A(f2, f5, a, f5);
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
            f3 = hl.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, se4.A(f3, f7, a, f8));
        if (z) {
            f4 = this.h.P;
        }
        float f9 = this.d;
        float A2 = se4.A(f4, f9, a, f9);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final iyc c() {
        jyc jycVar = this.h;
        if (jycVar.J >= 1.0f) {
            return new iyc(jycVar, d());
        }
        return new iyc(jycVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (jyc.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public iyc(jyc jycVar, float f) {
        this.h = jycVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public iyc(jyc jycVar, float f, iyc iycVar) {
        this.h = jycVar;
        this.f = iycVar.f;
        this.b = f;
        this.a = f;
        this.c = iycVar.c;
        this.d = iycVar.d;
        this.e = iycVar.e;
        this.g = iycVar.g;
    }
}
