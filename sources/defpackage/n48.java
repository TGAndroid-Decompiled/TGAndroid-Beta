package defpackage;
public final class n48 implements wy2 {
    public final qo1 a;

    public n48(qo1 qo1Var) {
        this.a = qo1Var;
    }

    @Override
    public final jz2 getContext() {
        return x44.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof qj9;
        qo1 qo1Var = this.a;
        if (z) {
            qo1Var.a(null, ((qj9) obj).a);
        } else {
            qo1Var.a(obj, null);
        }
    }
}
