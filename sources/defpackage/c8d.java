package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class c8d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final d8d h;

    public c8d(d8d d8dVar, c8d c8dVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float z2;
        float f3;
        this.h = d8dVar;
        this.f = z;
        this.b = f;
        this.a = c8dVar != null ? c8dVar.a : f;
        if (c8dVar != null && !z) {
            uptimeMillis = c8dVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (c8dVar != null && z) {
            f2 = c8dVar.a();
        } else {
            f2 = 0.0f;
        }
        if (c8dVar != null) {
            float f5 = c8dVar.c;
            f4 = ho4.z(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (c8dVar == null) {
            z2 = d8dVar.P;
        } else {
            float f6 = c8dVar.d;
            z2 = ho4.z(1.0f, f6, f2, f6);
        }
        this.d = z2;
        if (c8dVar == null) {
            f3 = (-bm.O(44.0f)) * 0.1f;
        } else {
            f3 = c8dVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return d8d.T.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float z2 = ho4.z(f2, f5, a, f5);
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
            f3 = bm.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, ho4.z(f3, f7, a, f8));
        if (z) {
            f4 = this.h.P;
        }
        float f9 = this.d;
        float z3 = ho4.z(f4, f9, a, f9);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final c8d c() {
        d8d d8dVar = this.h;
        if (d8dVar.J >= 1.0f) {
            return new c8d(d8dVar, d());
        }
        return new c8d(d8dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (d8d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public c8d(d8d d8dVar, float f) {
        this.h = d8dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public c8d(d8d d8dVar, float f, c8d c8dVar) {
        this.h = d8dVar;
        this.f = c8dVar.f;
        this.b = f;
        this.a = f;
        this.c = c8dVar.c;
        this.d = c8dVar.d;
        this.e = c8dVar.e;
        this.g = c8dVar.g;
    }
}
