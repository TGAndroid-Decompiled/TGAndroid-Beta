package defpackage;

import android.graphics.Paint;
public final class oqa {
    public final Paint[] a = new Paint[k09.G(3).length];
    public z6c b;
    public float c;
    public float d;
    public float e;
    public float f;

    public oqa(z6c z6cVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(5);
                i++;
            } else {
                this.b = z6cVar;
                return;
            }
        }
    }

    public final void a(Paint paint, float f) {
        mqa M0 = d7c.M0(this.b);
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
        eb5 eb5Var = M0.e;
        lqa i = M0.i(1);
        if (mqa.d(i)) {
            eb5Var.b(i.i);
            db5 db5Var = i.h;
            if (db5Var == null) {
                db5Var = eb5.s;
            }
            eb5Var.d = db5Var;
            M0.e.f(paint, f3, f5, f6, f7, f * i.k);
            return;
        }
        i.c.f(paint, f3, f5, f6, f7, f);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[k09.F(i)];
        mqa M0 = d7c.M0(this.b);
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
