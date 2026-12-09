package defpackage;
public final class pfd implements xe0 {
    public final q55 a;

    public pfd(q55 q55Var) {
        this.a = q55Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        eh9 eh9Var = this.a.y;
        eh9Var.sendMessage(eh9Var.obtainMessage(1, valueOf));
    }
}
