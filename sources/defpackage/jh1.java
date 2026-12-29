package defpackage;

import android.view.View;
public final class jh1 extends rzh {
    public dc7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final kh1 f;

    public jh1(kh1 kh1Var) {
        this.f = kh1Var;
    }

    @Override
    public final void a() {
        dc7 dc7Var = this.a;
        kh1 kh1Var = this.f;
        if (dc7Var != null) {
            int indexOf = kh1Var.t0.indexOf(dc7Var) + kh1Var.I.f;
            if (indexOf >= 0) {
                kh1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            kh1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        kh1Var.Z = true;
        kh1Var.q1();
        nm.h3(new nt0(this, (byte) 28));
    }

    @Override
    public final void c() {
        kh1 kh1Var = this.f;
        kh1Var.O0 = kh1Var.getNotificationCenter().p(kh1.V0, kh1Var.O0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof pd2) {
            this.f.h.add((pd2) view);
        }
    }
}
