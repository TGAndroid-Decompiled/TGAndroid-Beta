package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class g9b {
    public final int a;
    public final uc b;
    public final l25 c;
    public int d;
    public int e;
    public final kl f;
    public final kl g;
    public boolean h;
    public sd7 i;
    public int j;

    public g9b(View view) {
        uc ucVar = new uc(view, (byte) 6);
        this.a = pdc.t0;
        this.b = ucVar;
        t43 t43Var = t43.h;
        this.f = new kl(ucVar, 350L, t43Var);
        this.g = new kl(ucVar, 350L, t43Var);
        l25 l25Var = new l25();
        this.c = l25Var;
        l25Var.a = true;
        l25Var.b = true;
        b(false);
        float O = gl.O(2.0f);
        Paint paint = l25Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = nrb.b;
        kl klVar = this.g;
        kl klVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = pqb.w0(null, pqb.Yk, false);
                    n = pqb.w0(null, pqb.Zk, false);
                } else {
                    sd7 sd7Var = this.i;
                    if (sd7Var != null) {
                        m = sd7Var.m(pqb.I.o());
                        n = this.i.n(pqb.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    klVar2.a(m, true);
                    klVar.a(n, true);
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        int a = klVar2.a(this.d, false);
        int a2 = klVar.a(this.e, false);
        l25 l25Var = this.c;
        l25Var.d(a, a2, 0, 0);
        l25Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return l25Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = nrb.b;
        d(pqb.w0(null, pqb.Yk, false), pqb.w0(null, pqb.Zk, false), z);
    }

    public final void c(sd7 sd7Var, boolean z) {
        this.i = sd7Var;
        this.j = nrb.b;
        if (sd7Var != null) {
            this.h = false;
            d(sd7Var.m(pqb.I.o()), sd7Var.n(pqb.I.o()), z);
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
