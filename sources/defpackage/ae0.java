package defpackage;
public final class ae0 implements xb1 {
    public final zd0[] a;

    public ae0(zd0[] zd0VarArr) {
        this.a = zd0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (zd0 zd0Var : this.a) {
            lr3 lr3Var = zd0Var.f;
            if (lr3Var != null) {
                lr3Var.dispose();
            } else {
                dw5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
