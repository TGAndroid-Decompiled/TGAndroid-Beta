package defpackage;
public final class ve8 implements v03 {
    public final pp1 a;

    public ve8(pp1 pp1Var) {
        this.a = pp1Var;
    }

    @Override
    public final i13 getContext() {
        return o84.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof cu9;
        pp1 pp1Var = this.a;
        if (z) {
            pp1Var.a(null, ((cu9) obj).a);
        } else {
            pp1Var.a(obj, null);
        }
    }
}
