package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class n2d {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final o2d h;

    public n2d(o2d o2dVar, n2d n2dVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float A;
        float f3;
        this.h = o2dVar;
        this.f = z;
        this.b = f;
        this.a = n2dVar != null ? n2dVar.a : f;
        if (n2dVar != null && !z) {
            uptimeMillis = n2dVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (n2dVar != null && z) {
            f2 = n2dVar.a();
        } else {
            f2 = 0.0f;
        }
        if (n2dVar != null) {
            float f5 = n2dVar.c;
            f4 = ah4.A(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (n2dVar == null) {
            A = o2dVar.P;
        } else {
            float f6 = n2dVar.d;
            A = ah4.A(1.0f, f6, f2, f6);
        }
        this.d = A;
        if (n2dVar == null) {
            f3 = (-am.O(44.0f)) * 0.1f;
        } else {
            f3 = n2dVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.J >= 1.0f) {
            return 1.0f;
        }
        return o2d.T.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float A = ah4.A(f2, f5, a, f5);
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
            f3 = am.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, ah4.A(f3, f7, a, f8));
        if (z) {
            f4 = this.h.P;
        }
        float f9 = this.d;
        float A2 = ah4.A(f4, f9, a, f9);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final n2d c() {
        o2d o2dVar = this.h;
        if (o2dVar.J >= 1.0f) {
            return new n2d(o2dVar, d());
        }
        return new n2d(o2dVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (o2d.T.getInterpolation(this.h.J) * (f - f2)) + f2;
    }

    public n2d(o2d o2dVar, float f) {
        this.h = o2dVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public n2d(o2d o2dVar, float f, n2d n2dVar) {
        this.h = o2dVar;
        this.f = n2dVar.f;
        this.b = f;
        this.a = f;
        this.c = n2dVar.c;
        this.d = n2dVar.d;
        this.e = n2dVar.e;
        this.g = n2dVar.g;
    }
}
