package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class nab {
    public final int a;
    public final vc b;
    public final g35 c;
    public int d;
    public int e;
    public final ll f;
    public final ll g;
    public boolean h;
    public ue7 i;
    public int j;

    public nab(View view) {
        vc vcVar = new vc(view, (byte) 6);
        this.a = wec.t0;
        this.b = vcVar;
        v43 v43Var = v43.h;
        this.f = new ll(vcVar, 350L, v43Var);
        this.g = new ll(vcVar, 350L, v43Var);
        g35 g35Var = new g35();
        this.c = g35Var;
        g35Var.a = true;
        g35Var.b = true;
        b(false);
        float O = hl.O(2.0f);
        Paint paint = g35Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = vsb.b;
        ll llVar = this.g;
        ll llVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = xrb.w0(null, xrb.Yk, false);
                    n = xrb.w0(null, xrb.Zk, false);
                } else {
                    ue7 ue7Var = this.i;
                    if (ue7Var != null) {
                        m = ue7Var.m(xrb.I.o());
                        n = this.i.n(xrb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    llVar2.a(m, true);
                    llVar.a(n, true);
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        int a = llVar2.a(this.d, false);
        int a2 = llVar.a(this.e, false);
        g35 g35Var = this.c;
        g35Var.d(a, a2, 0, 0);
        g35Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return g35Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = vsb.b;
        d(xrb.w0(null, xrb.Yk, false), xrb.w0(null, xrb.Zk, false), z);
    }

    public final void c(ue7 ue7Var, boolean z) {
        this.i = ue7Var;
        this.j = vsb.b;
        if (ue7Var != null) {
            this.h = false;
            d(ue7Var.m(xrb.I.o()), ue7Var.n(xrb.I.o()), z);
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
        vc vcVar = this.b;
        if (vcVar != null) {
            vcVar.run();
        }
    }
}
