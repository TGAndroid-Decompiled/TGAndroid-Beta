package defpackage;
public final class ud0 implements rb1 {
    public final td0[] a;

    public ud0(td0[] td0VarArr) {
        this.a = td0VarArr;
    }

    @Override
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (td0 td0Var : this.a) {
            fr3 fr3Var = td0Var.f;
            if (fr3Var != null) {
                fr3Var.dispose();
            } else {
                ov5.e("handle");
                throw null;
            }
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
