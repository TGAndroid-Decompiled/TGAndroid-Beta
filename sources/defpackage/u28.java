package defpackage;
public final class u28 implements kx2 {
    public final rn1 a;

    public u28(rn1 rn1Var) {
        this.a = rn1Var;
    }

    @Override
    public final xx2 getContext() {
        return g34.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof xh9;
        rn1 rn1Var = this.a;
        if (z) {
            rn1Var.a(null, ((xh9) obj).a);
        } else {
            rn1Var.a(obj, null);
        }
    }
}
