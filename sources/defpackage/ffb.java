package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class ffb {
    public final int a;
    public final gd b;
    public final r65 c;
    public int d;
    public int e;
    public final fm f;
    public final fm g;
    public boolean h;
    public ni7 i;
    public int j;

    public ffb(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.a = njc.t0;
        this.b = gdVar;
        t63 t63Var = t63.h;
        this.f = new fm(gdVar, 350L, t63Var);
        this.g = new fm(gdVar, 350L, t63Var);
        r65 r65Var = new r65();
        this.c = r65Var;
        r65Var.a = true;
        r65Var.b = true;
        b(false);
        float O = bm.O(2.0f);
        Paint paint = r65Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = lxb.b;
        fm fmVar = this.g;
        fm fmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = nwb.x0(null, nwb.Wk, false);
                    n = nwb.x0(null, nwb.Xk, false);
                } else {
                    ni7 ni7Var = this.i;
                    if (ni7Var != null) {
                        m = ni7Var.m(nwb.I.o());
                        n = this.i.n(nwb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    fmVar2.a(m, true);
                    fmVar.a(n, true);
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        int a = fmVar2.a(this.d, false);
        int a2 = fmVar.a(this.e, false);
        r65 r65Var = this.c;
        r65Var.d(a, a2, 0, 0);
        r65Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return r65Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = lxb.b;
        d(nwb.x0(null, nwb.Wk, false), nwb.x0(null, nwb.Xk, false), z);
    }

    public final void c(ni7 ni7Var, boolean z) {
        this.i = ni7Var;
        this.j = lxb.b;
        if (ni7Var != null) {
            this.h = false;
            d(ni7Var.m(nwb.I.o()), ni7Var.n(nwb.I.o()), z);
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
