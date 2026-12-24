package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class mib {
    public final int a;
    public final gd b;
    public final u75 c;
    public int d;
    public int e;
    public final fm f;
    public final fm g;
    public boolean h;
    public fk7 i;
    public int j;

    public mib(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.a = znc.t0;
        this.b = gdVar;
        a73 a73Var = a73.h;
        this.f = new fm(gdVar, 350L, a73Var);
        this.g = new fm(gdVar, 350L, a73Var);
        u75 u75Var = new u75();
        this.c = u75Var;
        u75Var.a = true;
        u75Var.b = true;
        b(false);
        float O = bm.O(2.0f);
        Paint paint = u75Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = r1c.b;
        fm fmVar = this.g;
        fm fmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = p0c.v0(null, p0c.Qk, false);
                    n = p0c.v0(null, p0c.Rk, false);
                } else {
                    fk7 fk7Var = this.i;
                    if (fk7Var != null) {
                        m = fk7Var.m(p0c.I.o());
                        n = this.i.n(p0c.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    fmVar2.a(m, true);
                    fmVar.a(n, true);
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        int a = fmVar2.a(this.d, false);
        int a2 = fmVar.a(this.e, false);
        u75 u75Var = this.c;
        u75Var.d(a, a2, 0, 0);
        u75Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return u75Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = r1c.b;
        d(p0c.v0(null, p0c.Qk, false), p0c.v0(null, p0c.Rk, false), z);
    }

    public final void c(fk7 fk7Var, boolean z) {
        this.i = fk7Var;
        this.j = r1c.b;
        if (fk7Var != null) {
            this.h = false;
            d(fk7Var.m(p0c.I.o()), fk7Var.n(p0c.I.o()), z);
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
