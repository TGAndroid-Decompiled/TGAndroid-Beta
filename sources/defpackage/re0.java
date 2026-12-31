package defpackage;
public final class re0 implements tb1 {
    public final qe0[] a;

    public re0(qe0[] qe0VarArr) {
        this.a = qe0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (qe0 qe0Var : this.a) {
            er3 er3Var = qe0Var.f;
            if (er3Var != null) {
                er3Var.dispose();
            } else {
                lv5.f("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
