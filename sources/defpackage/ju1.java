package defpackage;

import android.view.View;
public final class ju1 extends s7i {
    public z77 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final wu1 h;

    public ju1(wu1 wu1Var) {
        this.h = wu1Var;
    }

    @Override
    public final void a() {
        z77 z77Var = this.a;
        wu1 wu1Var = this.h;
        nt1 nt1Var = wu1Var.H0;
        if (z77Var != null) {
            nt1Var.O();
            int indexOf = wu1Var.R6.indexOf(this.a) + wu1Var.H0.N;
            if (indexOf >= 0) {
                wu1Var.G0.h1(indexOf, (int) ((this.e + this.g) - wu1Var.Y9), this.f);
            }
        } else {
            nt1Var.O();
            wu1Var.G0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        wu1Var.F3 = true;
        wu1Var.be(false);
        pm.h3(new ro1(this, (byte) 12));
    }

    @Override
    public final void c() {
        wu1 wu1Var = this.h;
        wu1Var.ra = wu1Var.getNotificationCenter().p(wu1.ee, wu1Var.ra, true);
        es1 es1Var = wu1Var.fb;
        if (es1Var.n) {
            es1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            hc2Var.setDelegate(null);
            hc2Var.setResourcesProvider(null);
        }
    }
}
