package defpackage;
public final class g32 implements vd, n32, kz4 {
    public final p32 a;

    public g32(p32 p32Var) {
        this.a = p32Var;
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.y2.getKeyboardHeight() >= bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void l(boolean z) {
        p32 p32Var = this.a;
        if (!p32Var.c0()) {
            p32Var.U.d(0.0f);
        }
    }

    @Override
    public final void u(de deVar, int i) {
        this.a.d.dismiss();
    }
}
