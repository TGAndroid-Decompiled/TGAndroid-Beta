package defpackage;
public final class n18 implements ix2 {
    public final rn1 a;

    public n18(rn1 rn1Var) {
        this.a = rn1Var;
    }

    @Override
    public final vx2 getContext() {
        return d34.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof qg9;
        rn1 rn1Var = this.a;
        if (z) {
            rn1Var.a(null, ((qg9) obj).a);
        } else {
            rn1Var.a(obj, null);
        }
    }
}
