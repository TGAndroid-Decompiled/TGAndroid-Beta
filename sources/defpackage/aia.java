package defpackage;

import android.graphics.Paint;
public final class aia {
    public final Paint[] a = new Paint[ft8.G(3).length];
    public cyb b;
    public float c;
    public float d;
    public float e;
    public float f;

    public aia(cyb cybVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(5);
                i++;
            } else {
                this.b = cybVar;
                return;
            }
        }
    }

    public final void a(Paint paint, float f) {
        yha L0 = gyb.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        k55 k55Var = L0.e;
        xha i = L0.i(1);
        if (yha.d(i)) {
            k55Var.c(i.i);
            j55 j55Var = i.h;
            if (j55Var == null) {
                j55Var = k55.x;
            }
            k55Var.d = j55Var;
            L0.e.t(paint, f3, f5, f6, f7, f * i.k);
            return;
        }
        i.c.t(paint, f3, f5, f6, f7, f);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[ft8.F(i)];
        yha L0 = gyb.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
        }
        L0.a(i, paint, f3, f4, this.e, this.f, f);
        return paint;
    }

    public final void c(float f, float f2, float f3, float f4) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }
}
