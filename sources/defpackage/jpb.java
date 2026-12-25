package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class jpb {
    public final int a;
    public final he b;
    public final gd5 c;
    public int d;
    public int e;
    public final gn f;
    public final gn g;
    public boolean h;
    public sp7 i;
    public int j;

    public jpb(View view) {
        he heVar = new he(view, (byte) 5);
        this.a = yuc.w0;
        this.b = heVar;
        k93 k93Var = k93.h;
        this.f = new gn(heVar, 350L, k93Var);
        this.g = new gn(heVar, 350L, k93Var);
        gd5 gd5Var = new gd5();
        this.c = gd5Var;
        gd5Var.a = true;
        gd5Var.b = true;
        b(false);
        float O = cn.O(2.0f);
        Paint paint = gd5Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = f8c.b;
        gn gnVar = this.g;
        gn gnVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = d7c.v0(null, d7c.Qk, false);
                    n = d7c.v0(null, d7c.Rk, false);
                } else {
                    sp7 sp7Var = this.i;
                    if (sp7Var != null) {
                        m = sp7Var.m(d7c.I.o());
                        n = this.i.n(d7c.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    gnVar2.a(m, true);
                    gnVar.a(n, true);
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        int a = gnVar2.a(this.d, false);
        int a2 = gnVar.a(this.e, false);
        gd5 gd5Var = this.c;
        gd5Var.d(a, a2, 0, 0);
        gd5Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return gd5Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = f8c.b;
        d(d7c.v0(null, d7c.Qk, false), d7c.v0(null, d7c.Rk, false), z);
    }

    public final void c(sp7 sp7Var, boolean z) {
        this.i = sp7Var;
        this.j = f8c.b;
        if (sp7Var != null) {
            this.h = false;
            d(sp7Var.m(d7c.I.o()), sp7Var.n(d7c.I.o()), z);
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
