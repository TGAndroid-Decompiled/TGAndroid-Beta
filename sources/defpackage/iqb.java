package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class iqb {
    public final int a;
    public final he b;
    public final jd5 c;
    public int d;
    public int e;
    public final gn f;
    public final gn g;
    public boolean h;
    public fq7 i;
    public int j;

    public iqb(View view) {
        he heVar = new he(view, (byte) 5);
        this.a = hwc.w0;
        this.b = heVar;
        m93 m93Var = m93.h;
        this.f = new gn(heVar, 350L, m93Var);
        this.g = new gn(heVar, 350L, m93Var);
        jd5 jd5Var = new jd5();
        this.c = jd5Var;
        jd5Var.a = true;
        jd5Var.b = true;
        b(false);
        float O = cn.O(2.0f);
        Paint paint = jd5Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = n9c.b;
        gn gnVar = this.g;
        gn gnVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = l8c.v0(null, l8c.Qk, false);
                    n = l8c.v0(null, l8c.Rk, false);
                } else {
                    fq7 fq7Var = this.i;
                    if (fq7Var != null) {
                        m = fq7Var.m(l8c.I.o());
                        n = this.i.n(l8c.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    gnVar2.a(m, true);
                    gnVar.a(n, true);
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        int a = gnVar2.a(this.d, false);
        int a2 = gnVar.a(this.e, false);
        jd5 jd5Var = this.c;
        jd5Var.d(a, a2, 0, 0);
        jd5Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return jd5Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = n9c.b;
        d(l8c.v0(null, l8c.Qk, false), l8c.v0(null, l8c.Rk, false), z);
    }

    public final void c(fq7 fq7Var, boolean z) {
        this.i = fq7Var;
        this.j = n9c.b;
        if (fq7Var != null) {
            this.h = false;
            d(fq7Var.m(l8c.I.o()), fq7Var.n(l8c.I.o()), z);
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
        he heVar = this.b;
        if (heVar != null) {
            heVar.run();
        }
    }
}
