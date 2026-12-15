package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class h4d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final i4d h;

    public h4d(i4d i4dVar, h4d h4dVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float z2;
        float f3;
        this.h = i4dVar;
        this.f = z;
        this.b = f;
        this.a = h4dVar != null ? h4dVar.a : f;
        if (h4dVar != null && !z) {
            uptimeMillis = h4dVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (h4dVar != null && z) {
            f2 = h4dVar.a();
        } else {
            f2 = 0.0f;
        }
        if (h4dVar != null) {
            float f5 = h4dVar.c;
            f4 = go4.z(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (h4dVar == null) {
            z2 = i4dVar.P;
        } else {
            float f6 = h4dVar.d;
            z2 = go4.z(1.0f, f6, f2, f6);
        }
        this.d = z2;
        if (h4dVar == null) {
            f3 = (-bm.O(44.0f)) * 0.1f;
        } else {
            f3 = h4dVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return i4d.T.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float z2 = go4.z(f2, f5, a, f5);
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
        canvas.translate(d, go4.z(f3, f7, a, f8));
        if (z) {
            f4 = this.h.P;
        }
        float f9 = this.d;
        float z3 = go4.z(f4, f9, a, f9);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final h4d c() {
        i4d i4dVar = this.h;
        if (i4dVar.J >= 1.0f) {
            return new h4d(i4dVar, d());
        }
        return new h4d(i4dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (i4d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public h4d(i4d i4dVar, float f) {
        this.h = i4dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public h4d(i4d i4dVar, float f, h4d h4dVar) {
        this.h = i4dVar;
        this.f = h4dVar.f;
        this.b = f;
        this.a = f;
        this.c = h4dVar.c;
        this.d = h4dVar.d;
        this.e = h4dVar.e;
        this.g = h4dVar.g;
    }
}
