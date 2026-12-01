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
            kq3 kq3Var = gd0Var.f;
            if (kq3Var != null) {
                kq3Var.dispose();
            } else {
                uu5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
