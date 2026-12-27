package defpackage;

import android.view.View;
public final class cx1 extends i5h {
    public vh7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final rx1 h;

    public cx1(rx1 rx1Var) {
        this.h = rx1Var;
    }

    @Override
    public final void a() {
        vh7 vh7Var = this.a;
        rx1 rx1Var = this.h;
        zv1 zv1Var = rx1Var.H0;
        if (vh7Var != null) {
            zv1Var.O();
            int indexOf = rx1Var.R6.indexOf(this.a) + rx1Var.H0.N;
            if (indexOf >= 0) {
                rx1Var.G0.h1(indexOf, (int) ((this.e + this.g) - rx1Var.Y9), this.f);
            }
        } else {
            zv1Var.O();
            rx1Var.G0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        rx1Var.F3 = true;
        rx1Var.Zd(false);
        an.h3(new tq1(this, (byte) 12));
    }

    @Override
    public final void c() {
        rx1 rx1Var = this.h;
        rx1Var.ra = rx1Var.getNotificationCenter().p(rx1.ee, rx1Var.ra, true);
        mu1 mu1Var = rx1Var.fb;
        if (mu1Var.n) {
            mu1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            wf2Var.setDelegate(null);
            wf2Var.setResourcesProvider(null);
        }
    }
}
