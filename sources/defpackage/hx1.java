package defpackage;

import android.view.View;
public final class hx1 extends tkf {
    public qh7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final wx1 h;

    public hx1(wx1 wx1Var) {
        this.h = wx1Var;
    }

    @Override
    public final void a() {
        qh7 qh7Var = this.a;
        wx1 wx1Var = this.h;
        ew1 ew1Var = wx1Var.H0;
        if (qh7Var != null) {
            ew1Var.O();
            int indexOf = wx1Var.Q6.indexOf(this.a) + wx1Var.H0.N;
            if (indexOf >= 0) {
                wx1Var.G0.h1(indexOf, (int) ((this.e + this.g) - wx1Var.X9), this.f);
            }
        } else {
            ew1Var.O();
            wx1Var.G0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        wx1Var.F3 = true;
        wx1Var.Vd(false);
        cn.g3(new xq1(this, (byte) 12));
    }

    @Override
    public final void c() {
        wx1 wx1Var = this.h;
        wx1Var.qa = wx1Var.getNotificationCenter().p(wx1.de, wx1Var.qa, true);
        ru1 ru1Var = wx1Var.eb;
        if (ru1Var.n) {
            ru1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            dg2Var.setDelegate(null);
            dg2Var.setResourcesProvider(null);
        }
    }
}
