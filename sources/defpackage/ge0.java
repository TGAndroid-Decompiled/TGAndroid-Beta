package defpackage;
public final class ge0 implements fc1 {
    public final fe0[] a;

    public ge0(fe0[] fe0VarArr) {
        this.a = fe0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (fe0 fe0Var : this.a) {
            bs3 bs3Var = fe0Var.f;
            if (bs3Var != null) {
                bs3Var.dispose();
            } else {
                by5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
