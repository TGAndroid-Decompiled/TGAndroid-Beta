package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class dfd {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final efd h;

    public dfd(efd efdVar, dfd dfdVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float z2;
        float f3;
        this.h = efdVar;
        this.f = z;
        this.b = f;
        this.a = dfdVar != null ? dfdVar.a : f;
        if (dfdVar != null && !z) {
            uptimeMillis = dfdVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (dfdVar != null && z) {
            f2 = dfdVar.a();
        } else {
            f2 = 0.0f;
        }
        if (dfdVar != null) {
            float f5 = dfdVar.c;
            f4 = nk4.z(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (dfdVar == null) {
            z2 = efdVar.S;
        } else {
            float f6 = dfdVar.d;
            z2 = nk4.z(1.0f, f6, f2, f6);
        }
        this.d = z2;
        if (dfdVar == null) {
            f3 = (-cm.O(44.0f)) * 0.1f;
        } else {
            f3 = dfdVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return efd.W.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float z2 = nk4.z(f2, f5, a, f5);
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
            f3 = cm.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, nk4.z(f3, f7, a, f8));
        if (z) {
            f4 = this.h.S;
        }
        float f9 = this.d;
        float z3 = nk4.z(f4, f9, a, f9);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final dfd c() {
        efd efdVar = this.h;
        if (efdVar.M >= 1.0f) {
            return new dfd(efdVar, d());
        }
        return new dfd(efdVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (efd.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public dfd(efd efdVar, float f) {
        this.h = efdVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public dfd(efd efdVar, float f, dfd dfdVar) {
        this.h = efdVar;
        this.f = dfdVar.f;
        this.b = f;
        this.a = f;
        this.c = dfdVar.c;
        this.d = dfdVar.d;
        this.e = dfdVar.e;
        this.g = dfdVar.g;
    }
}
