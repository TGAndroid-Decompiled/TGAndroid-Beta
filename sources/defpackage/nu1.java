package defpackage;

import android.view.View;
public final class nu1 extends v1f {
    public a77 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final cv1 h;

    public nu1(cv1 cv1Var) {
        this.h = cv1Var;
    }

    @Override
    public final void a() {
        a77 a77Var = this.a;
        cv1 cv1Var = this.h;
        lt1 lt1Var = cv1Var.D0;
        if (a77Var != null) {
            lt1Var.O();
            int indexOf = cv1Var.M6.indexOf(this.a) + cv1Var.D0.K;
            if (indexOf >= 0) {
                cv1Var.C0.h1(indexOf, (int) ((this.e + this.g) - cv1Var.R9), this.f);
            }
        } else {
            lt1Var.O();
            cv1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        cv1Var.B3 = true;
        cv1Var.Fd(false);
        hl.d3(new io1(this, (byte) 9));
    }

    @Override
    public final void c() {
        cv1 cv1Var = this.h;
        cv1Var.ha = cv1Var.getNotificationCenter().p(cv1.Kd, cv1Var.ha, true);
        yr1 yr1Var = cv1Var.Va;
        if (yr1Var.n) {
            yr1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            fc2Var.setDelegate(null);
            fc2Var.setResourcesProvider(null);
        }
    }
}
