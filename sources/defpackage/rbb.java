package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class rbb {
    public final int a;
    public final uc b;
    public final e45 c;
    public int d;
    public int e;
    public final kl f;
    public final kl g;
    public boolean h;
    public vf7 i;
    public int j;

    public rbb(View view) {
        uc ucVar = new uc(view, (byte) 6);
        this.a = bgc.t0;
        this.b = ucVar;
        q53 q53Var = q53.h;
        this.f = new kl(ucVar, 350L, q53Var);
        this.g = new kl(ucVar, 350L, q53Var);
        e45 e45Var = new e45();
        this.c = e45Var;
        e45Var.a = true;
        e45Var.b = true;
        b(false);
        float O = gl.O(2.0f);
        Paint paint = e45Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = aub.b;
        kl klVar = this.g;
        kl klVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = ctb.w0(null, ctb.Yk, false);
                    n = ctb.w0(null, ctb.Zk, false);
                } else {
                    vf7 vf7Var = this.i;
                    if (vf7Var != null) {
                        m = vf7Var.m(ctb.I.o());
                        n = this.i.n(ctb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    klVar2.a(m, true);
                    klVar.a(n, true);
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        int a = klVar2.a(this.d, false);
        int a2 = klVar.a(this.e, false);
        e45 e45Var = this.c;
        e45Var.d(a, a2, 0, 0);
        e45Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return e45Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = aub.b;
        d(ctb.w0(null, ctb.Yk, false), ctb.w0(null, ctb.Zk, false), z);
    }

    public final void c(vf7 vf7Var, boolean z) {
        this.i = vf7Var;
        this.j = aub.b;
        if (vf7Var != null) {
            this.h = false;
            d(vf7Var.m(ctb.I.o()), vf7Var.n(ctb.I.o()), z);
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
        uc ucVar = this.b;
        if (ucVar != null) {
            ucVar.run();
        }
    }
}
