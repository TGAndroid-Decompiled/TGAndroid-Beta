package defpackage;
public final class jf8 implements v13 {
    public final lq1 a;

    public jf8(lq1 lq1Var) {
        this.a = lq1Var;
    }

    @Override
    public final i23 getContext() {
        return t94.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof tu9;
        lq1 lq1Var = this.a;
        if (z) {
            lq1Var.a(null, ((tu9) obj).a);
        } else {
            lq1Var.a(obj, null);
        }
    }
}
