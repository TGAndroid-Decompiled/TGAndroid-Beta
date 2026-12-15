package defpackage;
public final class nhd implements ye0 {
    public final l65 a;

    public nhd(l65 l65Var) {
        this.a = l65Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        di9 di9Var = this.a.y;
        di9Var.sendMessage(di9Var.obtainMessage(1, valueOf));
    }
}
