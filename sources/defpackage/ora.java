package defpackage;

import android.graphics.Paint;
public final class ora {
    public final Paint[] a = new Paint[j19.G(3).length];
    public h8c b;
    public float c;
    public float d;
    public float e;
    public float f;

    public ora(h8c h8cVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(5);
                i++;
            } else {
                this.b = h8cVar;
                return;
            }
        }
    }

    public final void a(Paint paint, float f) {
        mra M0 = l8c.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = cn.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = cn.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        gb5 gb5Var = M0.e;
        lra i = M0.i(1);
        if (mra.d(i)) {
            gb5Var.b(i.i);
            fb5 fb5Var = i.h;
            if (fb5Var == null) {
                fb5Var = gb5.s;
            }
            gb5Var.d = fb5Var;
            M0.e.f(paint, f3, f5, f6, f7, f * i.k);
            return;
        }
        i.c.f(paint, f3, f5, f6, f7, f);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[j19.F(i)];
        mra M0 = l8c.M0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = cn.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = cn.q.y;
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
