package defpackage;
public final class f68 implements bz2 {
    public final yo1 a;

    public f68(yo1 yo1Var) {
        this.a = yo1Var;
    }

    @Override
    public final oz2 getContext() {
        return c54.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof il9;
        yo1 yo1Var = this.a;
        if (z) {
            yo1Var.a(null, ((il9) obj).a);
        } else {
            yo1Var.a(obj, null);
        }
    }
}
