package defpackage;
public final class hp9 extends j26 {
    public final k26 e;

    public hp9(k26 k26Var) {
        this.e = k26Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof hs2;
        k26 k26Var = this.e;
        if (z) {
            k26Var.resumeWith(jcf.a(((hs2) v).a));
        } else {
            k26Var.resumeWith(ltd.a(v));
        }
    }
}
