package defpackage;
public final class h9d implements pd0 {
    public final k15 a;

    public h9d(k15 k15Var) {
        this.a = k15Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        jb9 jb9Var = this.a.y;
        jb9Var.sendMessage(jb9Var.obtainMessage(1, valueOf));
    }
}
