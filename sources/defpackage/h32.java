package defpackage;
public final class h32 implements re, n32, f05 {
    public final p32 a;

    public h32(p32 p32Var) {
        this.a = p32Var;
    }

    @Override
    public final void d(boolean z) {
        p32 p32Var = this.a;
        if (!p32Var.d0()) {
            p32Var.a0.d(0.0f);
        }
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.B2.getKeyboardHeight() >= nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.d.dismiss();
    }
}
