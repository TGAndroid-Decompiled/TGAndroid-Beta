package defpackage;
public final class fx0 implements u32, ez4, vd {
    public final fy0 a;

    public fx0(fy0 fy0Var) {
        this.a = fy0Var;
    }

    @Override
    public final void c(boolean z) {
        fy0 fy0Var = this.a;
        if (fy0Var.f0 && z) {
            return;
        }
        fy0Var.m(true);
    }

    @Override
    public final Object n(Object obj) {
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
    public final void o(de deVar, int i) {
        this.a.m(false);
    }
}
