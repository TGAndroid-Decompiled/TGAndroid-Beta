package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class i0d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final j0d h;

    public i0d(j0d j0dVar, i0d i0dVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float z2;
        float f3;
        this.h = j0dVar;
        this.f = z;
        this.b = f;
        this.a = i0dVar != null ? i0dVar.a : f;
        if (i0dVar != null && !z) {
            uptimeMillis = i0dVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (i0dVar != null && z) {
            f2 = i0dVar.a();
        } else {
            f2 = 0.0f;
        }
        if (i0dVar != null) {
            float f5 = i0dVar.c;
            f4 = en4.z(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (i0dVar == null) {
            z2 = j0dVar.P;
        } else {
            float f6 = i0dVar.d;
            z2 = en4.z(1.0f, f6, f2, f6);
        }
        this.d = z2;
        if (i0dVar == null) {
            f3 = (-pl.O(44.0f)) * 0.1f;
        } else {
            f3 = i0dVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return j0d.T.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float z2 = en4.z(f2, f5, a, f5);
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
            f3 = pl.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, en4.z(f3, f7, a, f8));
        if (z) {
            f4 = this.h.P;
        }
        float f9 = this.d;
        float z3 = en4.z(f4, f9, a, f9);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final i0d c() {
        j0d j0dVar = this.h;
        if (j0dVar.J >= 1.0f) {
            return new i0d(j0dVar, d());
        }
        return new i0d(j0dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (j0d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public i0d(j0d j0dVar, float f) {
        this.h = j0dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public i0d(j0d j0dVar, float f, i0d i0dVar) {
        this.h = j0dVar;
        this.f = i0dVar.f;
        this.b = f;
        this.a = f;
        this.c = i0dVar.c;
        this.d = i0dVar.d;
        this.e = i0dVar.e;
        this.g = i0dVar.g;
    }
}
