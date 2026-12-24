package defpackage;
public final class bx0 implements n32, kz4, vd {
    public final by0 a;

    public bx0(by0 by0Var) {
        this.a = by0Var;
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void l(boolean z) {
        by0 by0Var = this.a;
        if (by0Var.f0 && z) {
            return;
        }
        by0Var.m(true);
    }

    @Override
    public final void u(de deVar, int i) {
        this.a.m(false);
    }
}
