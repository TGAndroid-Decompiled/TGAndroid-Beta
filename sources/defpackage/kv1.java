package defpackage;

import android.view.View;
public final class kv1 extends zbf {
    public fc7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final zv1 h;

    public kv1(zv1 zv1Var) {
        this.h = zv1Var;
    }

    @Override
    public final void a() {
        fc7 fc7Var = this.a;
        zv1 zv1Var = this.h;
        iu1 iu1Var = zv1Var.E0;
        if (fc7Var != null) {
            iu1Var.O();
            int indexOf = zv1Var.N6.indexOf(this.a) + zv1Var.E0.K;
            if (indexOf >= 0) {
                zv1Var.D0.h1(indexOf, (int) ((this.e + this.g) - zv1Var.T9), this.f);
            }
        } else {
            iu1Var.O();
            zv1Var.D0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        zv1Var.C3 = true;
        zv1Var.Ld(false);
        bm.g3(new ep1(this, (byte) 11));
    }

    @Override
    public final void c() {
        zv1 zv1Var = this.h;
        zv1Var.ma = zv1Var.getNotificationCenter().p(zv1.Yd, zv1Var.ma, true);
        xs1 xs1Var = zv1Var.ab;
        if (xs1Var.n) {
            xs1Var.e();
        }
    }

    @Override
    public final void d(View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.setDelegate(null);
            yd2Var.setResourcesProvider(null);
        }
    }
}
