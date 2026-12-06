package defpackage;

import android.view.View;
public final class rv1 extends y5f {
    public k97 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final gw1 h;

    public rv1(gw1 gw1Var) {
        this.h = gw1Var;
    }

    @Override
    public final void a() {
        k97 k97Var = this.a;
        gw1 gw1Var = this.h;
        pu1 pu1Var = gw1Var.D0;
        if (k97Var != null) {
            pu1Var.O();
            int indexOf = gw1Var.M6.indexOf(this.a) + gw1Var.D0.K;
            if (indexOf >= 0) {
                gw1Var.C0.h1(indexOf, (int) ((this.e + this.g) - gw1Var.R9), this.f);
            }
        } else {
            pu1Var.O();
            gw1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        gw1Var.B3 = true;
        gw1Var.Id(false);
        ul.e3(new hp1(this, (byte) 11));
    }

    @Override
    public final void c() {
        gw1 gw1Var = this.h;
        gw1Var.ha = gw1Var.getNotificationCenter().p(gw1.Sd, gw1Var.ha, true);
        ct1 ct1Var = gw1Var.Va;
        if (ct1Var.n) {
            ct1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            qd2Var.setDelegate(null);
            qd2Var.setResourcesProvider(null);
        }
    }
}
