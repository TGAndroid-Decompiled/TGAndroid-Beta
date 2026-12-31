package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class g9b {
    public final int a;
    public final fe b;
    public final g65 c;
    public int d;
    public int e;
    public final tm f;
    public final tm g;
    public boolean h;
    public wf7 i;
    public int j;

    public g9b(View view) {
        fe feVar = new fe(view, (byte) 5);
        this.a = zhf.w0;
        this.b = feVar;
        t43 t43Var = t43.h;
        this.f = new tm(feVar, 350L, t43Var);
        this.g = new tm(feVar, 350L, t43Var);
        g65 g65Var = new g65();
        this.c = g65Var;
        g65Var.a = true;
        g65Var.b = true;
        b(false);
        float O = pm.O(2.0f);
        Paint paint = g65Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = bwe.b;
        tm tmVar = this.g;
        tm tmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = ave.v0(null, ave.Qk, false);
                    n = ave.v0(null, ave.Rk, false);
                } else {
                    wf7 wf7Var = this.i;
                    if (wf7Var != null) {
                        m = wf7Var.m(ave.I.o());
                        n = this.i.n(ave.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    tmVar2.a(m, true);
                    tmVar.a(n, true);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        int a = tmVar2.a(this.d, false);
        int a2 = tmVar.a(this.e, false);
        g65 g65Var = this.c;
        g65Var.d(a, a2, 0, 0);
        g65Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return g65Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = bwe.b;
        d(ave.v0(null, ave.Qk, false), ave.v0(null, ave.Rk, false), z);
    }

    public final void c(wf7 wf7Var, boolean z) {
        this.i = wf7Var;
        this.j = bwe.b;
        if (wf7Var != null) {
            this.h = false;
            d(wf7Var.m(ave.I.o()), wf7Var.n(ave.I.o()), z);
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
        fe feVar = this.b;
        if (feVar != null) {
            feVar.run();
        }
    }
}
