package defpackage;
public final class nud implements jg0 {
    public final hc5 a;

    public nud(hc5 hc5Var) {
        this.a = hc5Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        rq9 rq9Var = this.a.y;
        rq9Var.sendMessage(rq9Var.obtainMessage(1, valueOf));
    }
}
