package defpackage;

import android.graphics.Paint;
public final class dha {
    public final Paint[] a = new Paint[vs8.G(3).length];
    public wie b;
    public float c;
    public float d;
    public float e;
    public float f;

    public dha(wie wieVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(5);
                i++;
            } else {
                this.b = wieVar;
                return;
            }
        }
    }

    public final void a(Paint paint, float f) {
        bha M0 = aje.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = nm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = nm.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        y65 y65Var = M0.e;
        aha i = M0.i(1);
        if (bha.d(i)) {
            y65Var.b(i.i);
            x65 x65Var = i.h;
            if (x65Var == null) {
                x65Var = y65.s;
            }
            y65Var.d = x65Var;
            M0.e.g(paint, f3, f5, f6, f7, f * i.k);
            return;
        }
        i.c.g(paint, f3, f5, f6, f7, f);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[vs8.F(i)];
        bha M0 = aje.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = nm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = nm.q.y;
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
