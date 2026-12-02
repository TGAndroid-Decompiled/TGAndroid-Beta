package defpackage;
public final class o48 implements wy2 {
    public final qo1 a;

    public o48(qo1 qo1Var) {
        this.a = qo1Var;
    }

    @Override
    public final jz2 getContext() {
        return x44.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof rj9;
        qo1 qo1Var = this.a;
        if (z) {
            qo1Var.a(null, ((rj9) obj).a);
        } else {
            qo1Var.a(obj, null);
        }
    }
}
