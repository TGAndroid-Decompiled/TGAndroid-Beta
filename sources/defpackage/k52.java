package defpackage;
public final class k52 implements we, q52, j45 {
    public final s52 a;

    public k52(s52 s52Var) {
        this.a = s52Var;
    }

    @Override
    public final void d(boolean z) {
        s52 s52Var = this.a;
        if (!s52Var.c0()) {
            s52Var.a0.d(0.0f);
        }
    }

    @Override
    public final Object l(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.B2.getKeyboardHeight() >= cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.d.dismiss();
    }
}
