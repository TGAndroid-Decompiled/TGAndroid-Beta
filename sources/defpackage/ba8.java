package defpackage;
public final class ba8 implements wy2 {
    public final ap1 a;

    public ba8(ap1 ap1Var) {
        this.a = ap1Var;
    }

    @Override
    public final jz2 getContext() {
        return a64.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof bo9;
        ap1 ap1Var = this.a;
        if (z) {
            ap1Var.a(null, ((bo9) obj).a);
        } else {
            ap1Var.a(obj, null);
        }
    }
}
