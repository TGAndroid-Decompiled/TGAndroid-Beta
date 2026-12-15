package defpackage;
public final class ahd implements ye0 {
    public final g65 a;

    public ahd(g65 g65Var) {
        this.a = g65Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        xh9 xh9Var = this.a.y;
        xh9Var.sendMessage(xh9Var.obtainMessage(1, valueOf));
    }
}
