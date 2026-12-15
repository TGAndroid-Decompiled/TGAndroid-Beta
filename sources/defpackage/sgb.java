package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class sgb {
    public final int a;
    public final gd b;
    public final m75 c;
    public int d;
    public int e;
    public final fm f;
    public final fm g;
    public boolean h;
    public dj7 i;
    public int j;

    public sgb(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.a = ilc.t0;
        this.b = gdVar;
        f73 f73Var = f73.h;
        this.f = new fm(gdVar, 350L, f73Var);
        this.g = new fm(gdVar, 350L, f73Var);
        m75 m75Var = new m75();
        this.c = m75Var;
        m75Var.a = true;
        m75Var.b = true;
        b(false);
        float O = bm.O(2.0f);
        Paint paint = m75Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = izb.b;
        fm fmVar = this.g;
        fm fmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = gyb.v0(null, gyb.Qk, false);
                    n = gyb.v0(null, gyb.Rk, false);
                } else {
                    dj7 dj7Var = this.i;
                    if (dj7Var != null) {
                        m = dj7Var.m(gyb.I.o());
                        n = this.i.n(gyb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    fmVar2.a(m, true);
                    fmVar.a(n, true);
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        int a = fmVar2.a(this.d, false);
        int a2 = fmVar.a(this.e, false);
        m75 m75Var = this.c;
        m75Var.d(a, a2, 0, 0);
        m75Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return m75Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = izb.b;
        d(gyb.v0(null, gyb.Qk, false), gyb.v0(null, gyb.Rk, false), z);
    }

    public final void c(dj7 dj7Var, boolean z) {
        this.i = dj7Var;
        this.j = izb.b;
        if (dj7Var != null) {
            this.h = false;
            d(dj7Var.m(gyb.I.o()), dj7Var.n(gyb.I.o()), z);
            return;
        }
        b(z);
    }

    public final void d(int i, int i2, boolean z) {
        this.d = i;
        this.e = i2;
        if (!z) {
            this.f.a(i, true);
            this.g.a(i2, true);
        }
        gd gdVar = this.b;
        if (gdVar != null) {
            gdVar.run();
        }
    }
}
