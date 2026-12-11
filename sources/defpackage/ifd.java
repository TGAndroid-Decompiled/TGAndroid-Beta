package defpackage;
public final class ifd implements xe0 {
    public final q55 a;

    public ifd(q55 q55Var) {
        this.a = q55Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        vg9 vg9Var = this.a.y;
        vg9Var.sendMessage(vg9Var.obtainMessage(1, valueOf));
    }
}
