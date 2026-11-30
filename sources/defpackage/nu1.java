package defpackage;

import android.view.View;
public final class nu1 extends a0f {
    public y57 a;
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
        y57 y57Var = this.a;
        cv1 cv1Var = this.h;
        lt1 lt1Var = cv1Var.D0;
        if (y57Var != null) {
            lt1Var.O();
            int indexOf = cv1Var.M6.indexOf(this.a) + cv1Var.D0.K;
            if (indexOf >= 0) {
                cv1Var.C0.h1(indexOf, (int) ((this.e + this.g) - cv1Var.Q9), this.f);
            }
        } else {
            lt1Var.O();
            cv1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        cv1Var.B3 = true;
        cv1Var.Fd(false);
        gl.d3(new io1(this, (byte) 9));
    }

    @Override
    public final void c() {
        cv1 cv1Var = this.h;
        cv1Var.ga = cv1Var.getNotificationCenter().p(cv1.Hd, cv1Var.ga, true);
        yr1 yr1Var = cv1Var.Ua;
        if (yr1Var.n) {
            yr1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            ec2Var.setDelegate(null);
            ec2Var.setResourcesProvider(null);
        }
    }
}
