package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class kob {
    public final int a;
    public final gd b;
    public final ac5 c;
    public int d;
    public int e;
    public final gm f;
    public final gm g;
    public boolean h;
    public uo7 i;
    public int j;

    public kob(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.a = ztc.w0;
        this.b = gdVar;
        i83 i83Var = i83.h;
        this.f = new gm(gdVar, 350L, i83Var);
        this.g = new gm(gdVar, 350L, i83Var);
        ac5 ac5Var = new ac5();
        this.c = ac5Var;
        ac5Var.a = true;
        ac5Var.b = true;
        b(false);
        float O = cm.O(2.0f);
        Paint paint = ac5Var.c;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final Paint a(RectF rectF) {
        int m;
        int n;
        int i = this.j;
        int i2 = m7c.b;
        gm gmVar = this.g;
        gm gmVar2 = this.f;
        if (i != i2) {
            this.j = i2;
            try {
                if (this.h) {
                    m = j6c.v0(null, j6c.Qk, false);
                    n = j6c.v0(null, j6c.Rk, false);
                } else {
                    uo7 uo7Var = this.i;
                    if (uo7Var != null) {
                        m = uo7Var.m(j6c.I.o());
                        n = this.i.n(j6c.I.o());
                    }
                }
                if (m != this.d || n != this.e) {
                    this.d = m;
                    this.e = n;
                    gmVar2.a(m, true);
                    gmVar.a(n, true);
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        int a = gmVar2.a(this.d, false);
        int a2 = gmVar.a(this.e, false);
        ac5 ac5Var = this.c;
        ac5Var.d(a, a2, 0, 0);
        ac5Var.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        return ac5Var.c;
    }

    public final void b(boolean z) {
        this.h = true;
        this.i = null;
        this.j = m7c.b;
        d(j6c.v0(null, j6c.Qk, false), j6c.v0(null, j6c.Rk, false), z);
    }

    public final void c(uo7 uo7Var, boolean z) {
        this.i = uo7Var;
        this.j = m7c.b;
        if (uo7Var != null) {
            this.h = false;
            d(uo7Var.m(j6c.I.o()), uo7Var.n(j6c.I.o()), z);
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
