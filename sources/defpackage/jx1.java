package defpackage;

import android.view.View;
public final class jx1 extends bmf {
    public fi7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final yx1 h;

    public jx1(yx1 yx1Var) {
        this.h = yx1Var;
    }

    @Override
    public final void a() {
        fi7 fi7Var = this.a;
        yx1 yx1Var = this.h;
        gw1 gw1Var = yx1Var.H0;
        if (fi7Var != null) {
            gw1Var.O();
            int indexOf = yx1Var.Q6.indexOf(this.a) + yx1Var.H0.N;
            if (indexOf >= 0) {
                yx1Var.G0.h1(indexOf, (int) ((this.e + this.g) - yx1Var.X9), this.f);
            }
        } else {
            gw1Var.O();
            yx1Var.G0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        yx1Var.F3 = true;
        yx1Var.Ud(false);
        cn.g3(new zq1(this, (byte) 12));
    }

    @Override
    public final void c() {
        yx1 yx1Var = this.h;
        yx1Var.qa = yx1Var.getNotificationCenter().p(yx1.de, yx1Var.qa, true);
        tu1 tu1Var = yx1Var.eb;
        if (tu1Var.n) {
            tu1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            eg2Var.setDelegate(null);
            eg2Var.setResourcesProvider(null);
        }
    }
}
