package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class keb {
    public final int a;
    public final gd b;
    public final n55 c;
    public int d;
    public int e;
    public final yl f;
    public final yl g;
    public boolean h;
    public gh7 i;
    public int j;

    public keb(View view) {
        gd gdVar = new gd(view, (byte) 6);
        this.a = uic.t0;
        this.b = gdVar;
        n63 n63Var = n63.h;
        this.f = new yl(gdVar, 350L, n63Var);
        this.g = new yl(gdVar, 350L, n63Var);
        n55 n55Var = new n55();
        this.c = n55Var;
        n55Var.a = true;
        n55Var.b = true;
        b(false);
        float O = ul.O(2.0f);
        Paint paint = n55Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = qwb.b;
        yl ylVar = this.g;
        yl ylVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = svb.x0(null, svb.Wk, false);
                    n = svb.x0(null, svb.Xk, false);
                } else {
                    gh7 gh7Var = this.i;
                    if (gh7Var != null) {
                        m = gh7Var.m(svb.I.o());
                        n = this.i.n(svb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    ylVar2.a(m, true);
                    ylVar.a(n, true);
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        int a = ylVar2.a(this.d, false);
        int a2 = ylVar.a(this.e, false);
        n55 n55Var = this.c;
        n55Var.d(a, a2, 0, 0);
        n55Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return n55Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = qwb.b;
        d(svb.x0(null, svb.Wk, false), svb.x0(null, svb.Xk, false), z);
    }

    public final void c(gh7 gh7Var, boolean z) {
        this.i = gh7Var;
        this.j = qwb.b;
        if (gh7Var != null) {
            this.h = false;
            d(gh7Var.m(svb.I.o()), gh7Var.n(svb.I.o()), z);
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
