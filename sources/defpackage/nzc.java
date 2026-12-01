package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class nzc {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final ozc h;

    public nzc(ozc ozcVar, nzc nzcVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float A;
        float f3;
        this.h = ozcVar;
        this.f = z;
        this.b = f;
        this.a = nzcVar != null ? nzcVar.a : f;
        if (nzcVar != null && !z) {
            uptimeMillis = nzcVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (nzcVar != null && z) {
            f2 = nzcVar.a();
        } else {
            f2 = 0.0f;
        }
        if (nzcVar != null) {
            float f5 = nzcVar.c;
            f4 = nf4.A(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (nzcVar == null) {
            A = ozcVar.P;
        } else {
            float f6 = nzcVar.d;
            A = nf4.A(1.0f, f6, f2, f6);
        }
        this.d = A;
        if (nzcVar == null) {
            f3 = (-gl.O(44.0f)) * 0.1f;
        } else {
            f3 = nzcVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return ozc.T.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float A = nf4.A(f2, f5, a, f5);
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
            f3 = gl.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, nf4.A(f3, f7, a, f8));
        if (z) {
            f4 = this.h.P;
        }
        float f9 = this.d;
        float A2 = nf4.A(f4, f9, a, f9);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final nzc c() {
        ozc ozcVar = this.h;
        if (ozcVar.J >= 1.0f) {
            return new nzc(ozcVar, d());
        }
        return new nzc(ozcVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (ozc.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public nzc(ozc ozcVar, float f) {
        this.h = ozcVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public nzc(ozc ozcVar, float f, nzc nzcVar) {
        this.h = ozcVar;
        this.f = nzcVar.f;
        this.b = f;
        this.a = f;
        this.c = nzcVar.c;
        this.d = nzcVar.d;
        this.e = nzcVar.e;
        this.g = nzcVar.g;
    }
}
