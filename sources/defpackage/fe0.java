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
            nr3 nr3Var = ee0Var.f;
            if (nr3Var != null) {
                nr3Var.dispose();
            } else {
                fx5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
