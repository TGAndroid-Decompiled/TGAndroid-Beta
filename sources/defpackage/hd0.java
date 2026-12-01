package defpackage;
public final class hd0 implements fb1 {
    public final gd0[] a;

    public hd0(gd0[] gd0VarArr) {
        this.a = gd0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (gd0 gd0Var : this.a) {
            lq3 lq3Var = gd0Var.f;
            if (lq3Var != null) {
                lq3Var.dispose();
            } else {
                vu5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
