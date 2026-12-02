package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class lcb {
    public final int a;
    public final cd b;
    public final y45 c;
    public int d;
    public int e;
    public final sl f;
    public final sl g;
    public boolean h;
    public pg7 i;
    public int j;

    public lcb(View view) {
        cd cdVar = new cd(view, (byte) 6);
        this.a = ygc.t0;
        this.b = cdVar;
        j63 j63Var = j63.h;
        this.f = new sl(cdVar, 350L, j63Var);
        this.g = new sl(cdVar, 350L, j63Var);
        y45 y45Var = new y45();
        this.c = y45Var;
        y45Var.a = true;
        y45Var.b = true;
        b(false);
        float O = ol.O(2.0f);
        Paint paint = y45Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = vub.b;
        sl slVar = this.g;
        sl slVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = xtb.w0(null, xtb.Yk, false);
                    n = xtb.w0(null, xtb.Zk, false);
                } else {
                    pg7 pg7Var = this.i;
                    if (pg7Var != null) {
                        m = pg7Var.m(xtb.I.o());
                        n = this.i.n(xtb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    slVar2.a(m, true);
                    slVar.a(n, true);
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        int a = slVar2.a(this.d, false);
        int a2 = slVar.a(this.e, false);
        y45 y45Var = this.c;
        y45Var.d(a, a2, 0, 0);
        y45Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return y45Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = vub.b;
        d(xtb.w0(null, xtb.Yk, false), xtb.w0(null, xtb.Zk, false), z);
    }

    public final void c(pg7 pg7Var, boolean z) {
        this.i = pg7Var;
        this.j = vub.b;
        if (pg7Var != null) {
            this.h = false;
            d(pg7Var.m(xtb.I.o()), pg7Var.n(xtb.I.o()), z);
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
        cd cdVar = this.b;
        if (cdVar != null) {
            cdVar.run();
        }
    }
}
