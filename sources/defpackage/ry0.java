package defpackage;
public final class ry0 implements q52, j45, we {
    public final rz0 a;

    public ry0(rz0 rz0Var) {
        this.a = rz0Var;
    }

    @Override
    public final void d(boolean z) {
        rz0 rz0Var = this.a;
        if (rz0Var.i0 && z) {
            return;
        }
        rz0Var.m(true);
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
