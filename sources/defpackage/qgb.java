package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class qgb {
    public final int a;
    public final gd b;
    public final k75 c;
    public int d;
    public int e;
    public final fm f;
    public final fm g;
    public boolean h;
    public bj7 i;
    public int j;

    public qgb(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.a = glc.t0;
        this.b = gdVar;
        f73 f73Var = f73.h;
        this.f = new fm(gdVar, 350L, f73Var);
        this.g = new fm(gdVar, 350L, f73Var);
        k75 k75Var = new k75();
        this.c = k75Var;
        k75Var.a = true;
        k75Var.b = true;
        b(false);
        float O = bm.O(2.0f);
        Paint paint = k75Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = gzb.b;
        fm fmVar = this.g;
        fm fmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = eyb.v0(null, eyb.Qk, false);
                    n = eyb.v0(null, eyb.Rk, false);
                } else {
                    bj7 bj7Var = this.i;
                    if (bj7Var != null) {
                        m = bj7Var.m(eyb.I.o());
                        n = this.i.n(eyb.I.o());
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
        k75 k75Var = this.c;
        k75Var.d(a, a2, 0, 0);
        k75Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return k75Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = gzb.b;
        d(eyb.v0(null, eyb.Qk, false), eyb.v0(null, eyb.Rk, false), z);
    }

    public final void c(bj7 bj7Var, boolean z) {
        this.i = bj7Var;
        this.j = gzb.b;
        if (bj7Var != null) {
            this.h = false;
            d(bj7Var.m(eyb.I.o()), bj7Var.n(eyb.I.o()), z);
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
