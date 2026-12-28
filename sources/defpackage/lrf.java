package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class lrf {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final mrf h;

    public lrf(mrf mrfVar, lrf lrfVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float z2;
        float f3;
        this.h = mrfVar;
        this.f = z;
        this.b = f;
        this.a = lrfVar != null ? lrfVar.a : f;
        if (lrfVar != null && !z) {
            uptimeMillis = lrfVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (lrfVar != null && z) {
            f2 = lrfVar.a();
        } else {
            f2 = 0.0f;
        }
        if (lrfVar != null) {
            float f5 = lrfVar.c;
            f4 = rh4.z(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (lrfVar == null) {
            z2 = mrfVar.S;
        } else {
            float f6 = lrfVar.d;
            z2 = rh4.z(1.0f, f6, f2, f6);
        }
        this.d = z2;
        if (lrfVar == null) {
            f3 = (-nm.O(44.0f)) * 0.1f;
        } else {
            f3 = lrfVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return mrf.W.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float z2 = rh4.z(f2, f5, a, f5);
        if (z2 <= 0.0f) {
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
            f3 = nm.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, rh4.z(f3, f7, a, f8));
        if (z) {
            f4 = this.h.S;
        }
        float f9 = this.d;
        float z3 = rh4.z(f4, f9, a, f9);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final lrf c() {
        mrf mrfVar = this.h;
        if (mrfVar.M >= 1.0f) {
            return new lrf(mrfVar, d());
        }
        return new lrf(mrfVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (mrf.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public lrf(mrf mrfVar, float f) {
        this.h = mrfVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public lrf(mrf mrfVar, float f, lrf lrfVar) {
        this.h = mrfVar;
        this.f = lrfVar.f;
        this.b = f;
        this.a = f;
        this.c = lrfVar.c;
        this.d = lrfVar.d;
        this.e = lrfVar.e;
        this.g = lrfVar.g;
    }
}
