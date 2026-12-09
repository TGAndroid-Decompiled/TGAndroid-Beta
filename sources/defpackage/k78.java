package defpackage;
public final class k78 implements gz2 {
    public final dp1 a;

    public k78(dp1 dp1Var) {
        this.a = dp1Var;
    }

    @Override
    public final tz2 getContext() {
        return g54.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof cm9;
        dp1 dp1Var = this.a;
        if (z) {
            dp1Var.a(null, ((cm9) obj).a);
        } else {
            dp1Var.a(obj, null);
        }
    }
}
