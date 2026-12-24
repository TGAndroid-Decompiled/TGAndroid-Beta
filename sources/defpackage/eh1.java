package defpackage;

import android.view.View;
public final class eh1 extends ybf {
    public fc7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final fh1 f;

    public eh1(fh1 fh1Var) {
        this.f = fh1Var;
    }

    @Override
    public final void a() {
        fc7 fc7Var = this.a;
        fh1 fh1Var = this.f;
        if (fc7Var != null) {
            int indexOf = fh1Var.q0.indexOf(fc7Var) + fh1Var.F.f;
            if (indexOf >= 0) {
                fh1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            fh1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        fh1Var.W = true;
        fh1Var.i1();
        bm.g3(new ys0(this, (byte) 27));
    }

    @Override
    public final void c() {
        fh1 fh1Var = this.f;
        fh1Var.L0 = fh1Var.getNotificationCenter().p(fh1.S0, fh1Var.L0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof yd2) {
            this.f.h.add((yd2) view);
        }
    }
}
