package defpackage;
public final class e88 implements qz2 {
    public final yo1 a;

    public e88(yo1 yo1Var) {
        this.a = yo1Var;
    }

    @Override
    public final d03 getContext() {
        return v54.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof bn9;
        yo1 yo1Var = this.a;
        if (z) {
            yo1Var.a(null, ((bn9) obj).a);
        } else {
            yo1Var.a(obj, null);
        }
    }
}
