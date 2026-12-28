package defpackage;

import android.view.View;
public final class lv1 extends awh {
    public xa7 a;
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
        xa7 xa7Var = this.a;
        yv1 yv1Var = this.h;
        ku1 ku1Var = yv1Var.H0;
        if (xa7Var != null) {
            ku1Var.O();
            int indexOf = yv1Var.R6.indexOf(this.a) + yv1Var.H0.N;
            if (indexOf >= 0) {
                yv1Var.G0.h1(indexOf, (int) ((this.e + this.g) - yv1Var.Y9), this.f);
            }
        } else {
            ku1Var.O();
            yv1Var.G0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        yv1Var.F3 = true;
        yv1Var.Zd(false);
        nm.h3(new ep1(this, (byte) 12));
    }

    @Override
    public final void c() {
        yv1 yv1Var = this.h;
        yv1Var.ra = yv1Var.getNotificationCenter().p(yv1.ee, yv1Var.ra, true);
        zs1 zs1Var = yv1Var.fb;
        if (zs1Var.n) {
            zs1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            od2Var.setDelegate(null);
            od2Var.setResourcesProvider(null);
        }
    }
}
