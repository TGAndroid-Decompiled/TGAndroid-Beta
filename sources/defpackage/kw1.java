package defpackage;

import android.view.View;
public final class kw1 extends ojf {
    public ug7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final zw1 h;

    public kw1(zw1 zw1Var) {
        this.h = zw1Var;
    }

    @Override
    public final void a() {
        ug7 ug7Var = this.a;
        zw1 zw1Var = this.h;
        iv1 iv1Var = zw1Var.G0;
        if (ug7Var != null) {
            iv1Var.O();
            int indexOf = zw1Var.P6.indexOf(this.a) + zw1Var.G0.N;
            if (indexOf >= 0) {
                zw1Var.F0.h1(indexOf, (int) ((this.e + this.g) - zw1Var.V9), this.f);
            }
        } else {
            iv1Var.O();
            zw1Var.F0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        zw1Var.E3 = true;
        zw1Var.Od(false);
        cm.f3(new fq1(this, (byte) 10));
    }

    @Override
    public final void c() {
        zw1 zw1Var = this.h;
        zw1Var.oa = zw1Var.getNotificationCenter().p(zw1.Zd, zw1Var.oa, true);
        wt1 wt1Var = zw1Var.cb;
        if (wt1Var.n) {
            wt1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            bf2Var.setDelegate(null);
            bf2Var.setResourcesProvider(null);
        }
    }
}
