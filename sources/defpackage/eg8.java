package defpackage;
public final class eg8 implements p13 {
    public final hq1 a;

    public eg8(hq1 hq1Var) {
        this.a = hq1Var;
    }

    @Override
    public final c23 getContext() {
        return p94.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof ov9;
        hq1 hq1Var = this.a;
        if (z) {
            hq1Var.a(null, ((ov9) obj).a);
        } else {
            hq1Var.a(obj, null);
        }
    }
}
