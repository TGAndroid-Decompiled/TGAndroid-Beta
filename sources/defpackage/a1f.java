package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class a1f {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final b1f h;

    public a1f(b1f b1fVar, a1f a1fVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float z2;
        float f3;
        this.h = b1fVar;
        this.f = z;
        this.b = f;
        this.a = a1fVar != null ? a1fVar.a : f;
        if (a1fVar != null && !z) {
            uptimeMillis = a1fVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (a1fVar != null && z) {
            f2 = a1fVar.a();
        } else {
            f2 = 0.0f;
        }
        if (a1fVar != null) {
            float f5 = a1fVar.c;
            f4 = kl4.z(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (a1fVar == null) {
            z2 = b1fVar.S;
        } else {
            float f6 = a1fVar.d;
            z2 = kl4.z(1.0f, f6, f2, f6);
        }
        this.d = z2;
        if (a1fVar == null) {
            f3 = (-an.O(44.0f)) * 0.1f;
        } else {
            f3 = a1fVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return b1f.W.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float z2 = kl4.z(f2, f5, a, f5);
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
            f3 = an.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, kl4.z(f3, f7, a, f8));
        if (z) {
            f4 = this.h.S;
        }
        float f9 = this.d;
        float z3 = kl4.z(f4, f9, a, f9);
        canvas.scale(z3, z3, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * z2));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final a1f c() {
        b1f b1fVar = this.h;
        if (b1fVar.M >= 1.0f) {
            return new a1f(b1fVar, d());
        }
        return new a1f(b1fVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (b1f.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public a1f(b1f b1fVar, float f) {
        this.h = b1fVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public a1f(b1f b1fVar, float f, a1f a1fVar) {
        this.h = b1fVar;
        this.f = a1fVar.f;
        this.b = f;
        this.a = f;
        this.c = a1fVar.c;
        this.d = a1fVar.d;
        this.e = a1fVar.e;
        this.g = a1fVar.g;
    }
}
