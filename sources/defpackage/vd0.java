package defpackage;
public final class vd0 implements sb1 {
    public final ud0[] a;

    public vd0(ud0[] ud0VarArr) {
        this.a = ud0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (ud0 ud0Var : this.a) {
            gr3 gr3Var = ud0Var.f;
            if (gr3Var != null) {
                gr3Var.dispose();
            } else {
                yv5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
