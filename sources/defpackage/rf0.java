package defpackage;
public final class rf0 implements td1 {
    public final qf0[] a;

    public rf0(qf0[] qf0VarArr) {
        this.a = qf0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (qf0 qf0Var : this.a) {
            yv3 yv3Var = qf0Var.f;
            if (yv3Var != null) {
                yv3Var.dispose();
            } else {
                n46.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
