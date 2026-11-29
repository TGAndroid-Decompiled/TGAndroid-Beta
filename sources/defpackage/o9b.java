package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class o9b {
    public final int a;
    public final vd b;
    public final g35 c;
    public int d;
    public int e;
    public final lm f;
    public final lm g;
    public boolean h;
    public oe7 i;
    public int j;

    public o9b(View view) {
        vd vdVar = new vd(view, (byte) 6);
        this.a = aec.t0;
        this.b = vdVar;
        r53 r53Var = r53.h;
        this.f = new lm(vdVar, 350L, r53Var);
        this.g = new lm(vdVar, 350L, r53Var);
        g35 g35Var = new g35();
        this.c = g35Var;
        g35Var.a = true;
        g35Var.b = true;
        b(false);
        float N = hm.N(2.0f);
        Paint paint = g35Var.c;
        paint.setStrokeWidth(N);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = asb.b;
        lm lmVar = this.g;
        lm lmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = brb.w0(null, brb.Yk, false);
                    n = brb.w0(null, brb.Zk, false);
                } else {
                    oe7 oe7Var = this.i;
                    if (oe7Var != null) {
                        m = oe7Var.m(brb.I.o());
                        n = this.i.n(brb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    lmVar2.a(m, true);
                    lmVar.a(n, true);
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        int a = lmVar2.a(this.d, false);
        int a2 = lmVar.a(this.e, false);
        g35 g35Var = this.c;
        g35Var.d(a, a2, 0, 0);
        g35Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return g35Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = asb.b;
        d(brb.w0(null, brb.Yk, false), brb.w0(null, brb.Zk, false), z);
    }

    public final void c(oe7 oe7Var, boolean z) {
        this.i = oe7Var;
        this.j = asb.b;
        if (oe7Var != null) {
            this.h = false;
            d(oe7Var.m(brb.I.o()), oe7Var.n(brb.I.o()), z);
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
        vd vdVar = this.b;
        if (vdVar != null) {
            vdVar.run();
        }
    }
}
