package defpackage;

import android.graphics.Paint;
public final class gra {
    public final Paint[] a = new Paint[g19.G(3).length];
    public krd b;
    public float c;
    public float d;
    public float e;
    public float f;

    public gra(krd krdVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(5);
                i++;
            } else {
                this.b = krdVar;
                return;
            }
        }
    }

    public final void a(Paint paint, float f) {
        era M0 = ord.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = an.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = an.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        ab5 ab5Var = M0.e;
        dra i = M0.i(1);
        if (era.d(i)) {
            ab5Var.b(i.i);
            za5 za5Var = i.h;
            if (za5Var == null) {
                za5Var = ab5.s;
            }
            ab5Var.d = za5Var;
            M0.e.e(paint, f3, f5, f6, f7, f * i.k);
            return;
        }
        i.c.e(paint, f3, f5, f6, f7, f);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[g19.F(i)];
        era M0 = ord.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = an.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = an.q.y;
        }
        M0.a(i, paint, f3, f4, this.e, this.f, f);
        return paint;
    }

    public final void c(float f, float f2, float f3, float f4) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }
}
