package defpackage;
public final class av9 extends i86 {
    public final j86 e;

    public av9(j86 j86Var) {
        this.e = j86Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof pu2;
        j86 j86Var = this.e;
        if (z) {
            j86Var.resumeWith(blf.a(((pu2) v).a));
        } else {
            j86Var.resumeWith(w1e.a(v));
        }
    }
}
