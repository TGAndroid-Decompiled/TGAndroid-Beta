package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
public final class c3g {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final long g;
    public final d3g h;

    public c3g(d3g d3gVar, c3g c3gVar, float f, boolean z) {
        long uptimeMillis;
        float f2;
        float A;
        float f3;
        this.h = d3gVar;
        this.f = z;
        this.b = f;
        this.a = c3gVar != null ? c3gVar.a : f;
        if (c3gVar != null && !z) {
            uptimeMillis = c3gVar.g;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.g = uptimeMillis;
        float f4 = 0.0f;
        if (c3gVar != null && z) {
            f2 = c3gVar.a();
        } else {
            f2 = 0.0f;
        }
        if (c3gVar != null) {
            float f5 = c3gVar.c;
            f4 = of4.A(1.0f, f5, f2, f5);
        }
        this.c = f4;
        if (c3gVar == null) {
            A = d3gVar.S;
        } else {
            float f6 = c3gVar.d;
            A = of4.A(1.0f, f6, f2, f6);
        }
        this.d = A;
        if (c3gVar == null) {
            f3 = (-pm.O(44.0f)) * 0.1f;
        } else {
            f3 = c3gVar.e * (1.0f - f2);
        }
        this.e = f3;
    }

    public final float a() {
        if (this.h.M >= 1.0f) {
            return 1.0f;
        }
        return d3g.W.getInterpolation(Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.g)) / 320.0f));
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
        float A = of4.A(f2, f5, a, f5);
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
            f3 = pm.O(44.0f) * 0.1f;
        } else {
            f3 = 0.0f;
        }
        canvas.translate(d, of4.A(f3, f7, a, f8));
        if (z) {
            f4 = this.h.S;
        }
        float f9 = this.d;
        float A2 = of4.A(f4, f9, a, f9);
        canvas.scale(A2, A2, measureText / 2.0f, (paint.descent() + paint.ascent()) / 2.0f);
        paint.setAlpha(Math.round(alpha * A));
        canvas.drawText(str, 0.0f, 0.0f, paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    public final c3g c() {
        d3g d3gVar = this.h;
        if (d3gVar.M >= 1.0f) {
            return new c3g(d3gVar, d());
        }
        return new c3g(d3gVar, d(), this);
    }

    public final float d() {
        float f = this.b;
        float f2 = this.a;
        return (d3g.W.getInterpolation(this.h.M) * (f - f2)) + f2;
    }

    public c3g(d3g d3gVar, float f) {
        this.h = d3gVar;
        this.f = false;
        this.b = f;
        this.a = f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.g = SystemClock.uptimeMillis();
    }

    public c3g(d3g d3gVar, float f, c3g c3gVar) {
        this.h = d3gVar;
        this.f = c3gVar.f;
        this.b = f;
        this.a = f;
        this.c = c3gVar.c;
        this.d = c3gVar.d;
        this.e = c3gVar.e;
        this.g = c3gVar.g;
    }
}
