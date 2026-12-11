package defpackage;

import android.view.View;
public final class sv1 extends k6f {
    public ca7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final hw1 h;

    public sv1(hw1 hw1Var) {
        this.h = hw1Var;
    }

    @Override
    public final void a() {
        ca7 ca7Var = this.a;
        hw1 hw1Var = this.h;
        qu1 qu1Var = hw1Var.D0;
        if (ca7Var != null) {
            qu1Var.O();
            int indexOf = hw1Var.M6.indexOf(this.a) + hw1Var.D0.K;
            if (indexOf >= 0) {
                hw1Var.C0.h1(indexOf, (int) ((this.e + this.g) - hw1Var.R9), this.f);
            }
        } else {
            qu1Var.O();
            hw1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        hw1Var.B3 = true;
        hw1Var.Jd(false);
        am.f3(new jp1(this, (byte) 11));
    }

    @Override
    public final void c() {
        hw1 hw1Var = this.h;
        hw1Var.la = hw1Var.getNotificationCenter().p(hw1.Wd, hw1Var.la, true);
        et1 et1Var = hw1Var.Za;
        if (et1Var.n) {
            et1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            td2Var.setDelegate(null);
            td2Var.setResourcesProvider(null);
        }
    }
}
