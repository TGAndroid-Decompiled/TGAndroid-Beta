package defpackage;
public final class uw0 implements p32, wx4, md {
    public final ux0 a;

    public uw0(ux0 ux0Var) {
        this.a = ux0Var;
    }

    @Override
    public final void c(boolean z) {
        ux0 ux0Var = this.a;
        if (ux0Var.f0 && z) {
            return;
        }
        ux0Var.m(true);
    }

    @Override
    public final Object j(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void n(pd pdVar, int i) {
        this.a.m(false);
    }
}
