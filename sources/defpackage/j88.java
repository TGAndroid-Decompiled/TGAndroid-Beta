package defpackage;
public final class j88 implements uy2 {
    public final wo1 a;

    public j88(wo1 wo1Var) {
        this.a = wo1Var;
    }

    @Override
    public final hz2 getContext() {
        return z54.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof im9;
        wo1 wo1Var = this.a;
        if (z) {
            wo1Var.a(null, ((im9) obj).a);
        } else {
            wo1Var.a(obj, null);
        }
    }
}
