package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class igd {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final jgd h;

    public igd(jgd jgdVar, igd igdVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float z2;
        float f3;
        this.h = jgdVar;
        this.f = z;
        this.b = f;
        this.a = igdVar != null ? igdVar.a : f;
        if (igdVar != null && !z) {
            uptimeMillis = igdVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (igdVar != null && z) {
            f2 = igdVar.a();
        } else {
            f2 = 0.0f;
        }
        if (igdVar != null) {
            float f5 = igdVar.c;
            f4 = pl4.z(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (igdVar == null) {
            z2 = jgdVar.S;
        } else {
            float f6 = igdVar.d;
            z2 = pl4.z(1.0f, f6, f2, f6);
        }
        this.d = z2;
        if (igdVar == null) {
            f3 = (-cn.O(44.0f)) * 0.1f;
        } else {
            f3 = igdVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return jgd.W.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float z2 = pl4.z(f2, f5, a, f5);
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
            f3 = cn.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, pl4.z(f3, f7, a, f8));
        if (z) {
            f4 = this.h.S;
        }
        float f9 = this.d;
        float z3 = pl4.z(f4, f9, a, f9);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final igd c() {
        jgd jgdVar = this.h;
        if (jgdVar.M >= 1.0f) {
            return new igd(jgdVar, d());
        }
        return new igd(jgdVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (jgd.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public igd(jgd jgdVar, float f) {
        this.h = jgdVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public igd(jgd jgdVar, float f, igd igdVar) {
        this.h = jgdVar;
        this.f = igdVar.f;
        this.b = f;
        this.a = f;
        this.c = igdVar.c;
        this.d = igdVar.d;
        this.e = igdVar.e;
        this.g = igdVar.g;
    }
}
