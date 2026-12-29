package defpackage;

import android.view.View;
public final class lv1 extends rzh {
    public dc7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final yv1 h;

    public lv1(yv1 yv1Var) {
        this.h = yv1Var;
    }

    @Override
    public final void a() {
        dc7 dc7Var = this.a;
        yv1 yv1Var = this.h;
        lu1 lu1Var = yv1Var.H0;
        if (dc7Var != null) {
            lu1Var.O();
            int indexOf = yv1Var.R6.indexOf(this.a) + yv1Var.H0.N;
            if (indexOf >= 0) {
                yv1Var.G0.h1(indexOf, (int) ((this.e + this.g) - yv1Var.Y9), this.f);
            }
        } else {
            lu1Var.O();
            yv1Var.G0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        yv1Var.F3 = true;
        yv1Var.be(false);
        nm.h3(new jp1(this, (byte) 12));
    }

    @Override
    public final void c() {
        yv1 yv1Var = this.h;
        yv1Var.ra = yv1Var.getNotificationCenter().p(yv1.ee, yv1Var.ra, true);
        bt1 bt1Var = yv1Var.fb;
        if (bt1Var.n) {
            bt1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            pd2Var.setDelegate(null);
            pd2Var.setResourcesProvider(null);
        }
    }
}
