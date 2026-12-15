package defpackage;
public final class fn9 extends t16 {
    public final u16 e;

    public fn9(u16 u16Var) {
        this.e = u16Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof js2;
        u16 u16Var = this.e;
        if (z) {
            u16Var.resumeWith(q8f.a(((js2) v).a));
        } else {
            u16Var.resumeWith(upd.a(v));
        }
    }
}
