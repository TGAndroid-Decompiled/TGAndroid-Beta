package defpackage;
public final class pf0 implements pd1 {
    public final of0[] a;

    public pf0(of0[] of0VarArr) {
        this.a = of0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (of0 of0Var : this.a) {
            uv3 uv3Var = of0Var.f;
            if (uv3Var != null) {
                uv3Var.dispose();
            } else {
                i46.f("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
