package defpackage;
public final class re0 implements wc1 {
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
            tu3 tu3Var = qe0Var.f;
            if (tu3Var != null) {
                tu3Var.dispose();
            } else {
                j36.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
