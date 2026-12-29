package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class evf {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final fvf h;

    public evf(fvf fvfVar, evf evfVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float z2;
        float f3;
        this.h = fvfVar;
        this.f = z;
        this.b = f;
        this.a = evfVar != null ? evfVar.a : f;
        if (evfVar != null && !z) {
            uptimeMillis = evfVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (evfVar != null && z) {
            f2 = evfVar.a();
        } else {
            f2 = 0.0f;
        }
        if (evfVar != null) {
            float f5 = evfVar.c;
            f4 = sh4.z(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (evfVar == null) {
            z2 = fvfVar.S;
        } else {
            float f6 = evfVar.d;
            z2 = sh4.z(1.0f, f6, f2, f6);
        }
        this.d = z2;
        if (evfVar == null) {
            f3 = (-nm.O(44.0f)) * 0.1f;
        } else {
            f3 = evfVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return fvf.W.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float z2 = sh4.z(f2, f5, a, f5);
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
        canvas.translate(d, sh4.z(f3, f7, a, f8));
        if (z) {
            f4 = this.h.S;
        }
        float f9 = this.d;
        float z3 = sh4.z(f4, f9, a, f9);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final evf c() {
        fvf fvfVar = this.h;
        if (fvfVar.M >= 1.0f) {
            return new evf(fvfVar, d());
        }
        return new evf(fvfVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (fvf.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public evf(fvf fvfVar, float f) {
        this.h = fvfVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public evf(fvf fvfVar, float f, evf evfVar) {
        this.h = fvfVar;
        this.f = evfVar.f;
        this.b = f;
        this.a = f;
        this.c = evfVar.c;
        this.d = evfVar.d;
        this.e = evfVar.e;
        this.g = evfVar.g;
    }
}
