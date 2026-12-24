package defpackage;
public final class sy0 implements s52, l45, we {
    public final sz0 a;

    public sy0(sz0 sz0Var) {
        this.a = sz0Var;
    }

    @Override
    public final void d(boolean z) {
        sz0 sz0Var = this.a;
        if (sz0Var.i0 && z) {
            return;
        }
        sz0Var.m(true);
    }

    @Override
    public final Object l(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.f.getKeyboardHeight() >= cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.m(false);
    }
}
