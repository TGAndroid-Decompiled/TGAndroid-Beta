package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class mcb {
    public final int a;
    public final dd b;
    public final z45 c;
    public int d;
    public int e;
    public final tl f;
    public final tl g;
    public boolean h;
    public qg7 i;
    public int j;

    public mcb(View view) {
        dd ddVar = new dd(view, (byte) 6);
        this.a = ygc.t0;
        this.b = ddVar;
        k63 k63Var = k63.h;
        this.f = new tl(ddVar, 350L, k63Var);
        this.g = new tl(ddVar, 350L, k63Var);
        z45 z45Var = new z45();
        this.c = z45Var;
        z45Var.a = true;
        z45Var.b = true;
        b(false);
        float O = pl.O(2.0f);
        Paint paint = z45Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = uub.b;
        tl tlVar = this.g;
        tl tlVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = wtb.w0(null, wtb.Yk, false);
                    n = wtb.w0(null, wtb.Zk, false);
                } else {
                    qg7 qg7Var = this.i;
                    if (qg7Var != null) {
                        m = qg7Var.m(wtb.I.o());
                        n = this.i.n(wtb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    tlVar2.a(m, true);
                    tlVar.a(n, true);
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        int a = tlVar2.a(this.d, false);
        int a2 = tlVar.a(this.e, false);
        z45 z45Var = this.c;
        z45Var.d(a, a2, 0, 0);
        z45Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return z45Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = uub.b;
        d(wtb.w0(null, wtb.Yk, false), wtb.w0(null, wtb.Zk, false), z);
    }

    public final void c(qg7 qg7Var, boolean z) {
        this.i = qg7Var;
        this.j = uub.b;
        if (qg7Var != null) {
            this.h = false;
            d(qg7Var.m(wtb.I.o()), qg7Var.n(wtb.I.o()), z);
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
        dd ddVar = this.b;
        if (ddVar != null) {
            ddVar.run();
        }
    }
}
