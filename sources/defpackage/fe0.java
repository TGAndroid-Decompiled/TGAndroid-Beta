package defpackage;
public final class fe0 implements cc1 {
    public final ee0[] a;

    public fe0(ee0[] ee0VarArr) {
        this.a = ee0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (ee0 ee0Var : this.a) {
            or3 or3Var = ee0Var.f;
            if (or3Var != null) {
                or3Var.dispose();
            } else {
                hx5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
