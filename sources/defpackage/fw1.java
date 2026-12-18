package defpackage;
public final class fw1 extends k21 {
    public final bf2 d;
    public final jw1 e;

    public fw1(jw1 jw1Var, bf2 bf2Var) {
        this.e = jw1Var;
        this.d = bf2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            cm.g3(new er1(this.e.a, (byte) 8), 250L);
        }
    }

    @Override
    public final void d() {
        zw1 zw1Var = this.e.a;
        bf2 bf2Var = this.d;
        zw1Var.Bc = bf2Var.getMessageObject().f1();
        zw1Var.Cc = 2;
        zw1Var.Dc = null;
        bf2Var.invalidate();
    }
}
