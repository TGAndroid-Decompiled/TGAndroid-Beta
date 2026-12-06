package defpackage;
public final class ax0 implements u32, ly4, td {
    public final ay0 a;

    public ax0(ay0 ay0Var) {
        this.a = ay0Var;
    }

    @Override
    public final void e(boolean z) {
        ay0 ay0Var = this.a;
        if (ay0Var.f0 && z) {
            return;
        }
        ay0Var.m(true);
    }

    @Override
    public final Object l(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= ul.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void r(wd wdVar, int i) {
        this.a.m(false);
    }
}
