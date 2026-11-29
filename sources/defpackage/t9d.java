package defpackage;
public final class t9d implements pe0 {
    public final f25 a;

    public t9d(f25 f25Var) {
        this.a = f25Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        tb9 tb9Var = this.a.y;
        tb9Var.sendMessage(tb9Var.obtainMessage(1, valueOf));
    }
}
