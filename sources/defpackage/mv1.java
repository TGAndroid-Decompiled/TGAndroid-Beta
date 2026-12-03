package defpackage;

import android.view.View;
public final class mv1 extends x3f {
    public s87 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final bw1 h;

    public mv1(bw1 bw1Var) {
        this.h = bw1Var;
    }

    @Override
    public final void a() {
        s87 s87Var = this.a;
        bw1 bw1Var = this.h;
        ku1 ku1Var = bw1Var.D0;
        if (s87Var != null) {
            ku1Var.O();
            int indexOf = bw1Var.M6.indexOf(this.a) + bw1Var.D0.K;
            if (indexOf >= 0) {
                bw1Var.C0.h1(indexOf, (int) ((this.e + this.g) - bw1Var.R9), this.f);
            }
        } else {
            ku1Var.O();
            bw1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        bw1Var.B3 = true;
        bw1Var.Gd(false);
        ol.d3(new ap1(this, (byte) 11));
    }

    @Override
    public final void c() {
        bw1 bw1Var = this.h;
        bw1Var.ha = bw1Var.getNotificationCenter().p(bw1.Kd, bw1Var.ha, true);
        ws1 ws1Var = bw1Var.Va;
        if (ws1Var.n) {
            ws1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            ld2Var.setDelegate(null);
            ld2Var.setResourcesProvider(null);
        }
    }
}
