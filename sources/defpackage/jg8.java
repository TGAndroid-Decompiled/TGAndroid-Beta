package defpackage;
public final class jg8 implements x13 {
    public final nq1 a;

    public jg8(nq1 nq1Var) {
        this.a = nq1Var;
    }

    @Override
    public final k23 getContext() {
        return v94.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof tv9;
        nq1 nq1Var = this.a;
        if (z) {
            nq1Var.a(null, ((tv9) obj).a);
        } else {
            nq1Var.a(obj, null);
        }
    }
}
