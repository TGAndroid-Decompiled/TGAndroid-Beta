package defpackage;
public final class m52 implements we, s52, l45 {
    public final u52 a;

    public m52(u52 u52Var) {
        this.a = u52Var;
    }

    @Override
    public final void d(boolean z) {
        u52 u52Var = this.a;
        if (!u52Var.c0()) {
            u52Var.a0.d(0.0f);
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
