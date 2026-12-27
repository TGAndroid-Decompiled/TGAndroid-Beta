package defpackage;
public final class tdf implements gg0 {
    public final bc5 a;

    public tdf(bc5 bc5Var) {
        this.a = bc5Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        lq9 lq9Var = this.a.y;
        lq9Var.sendMessage(lq9Var.obtainMessage(1, valueOf));
    }
}
