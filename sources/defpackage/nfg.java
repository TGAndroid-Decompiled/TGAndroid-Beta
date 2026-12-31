package defpackage;
public final class nfg implements hf0 {
    public final f55 a;

    public nfg(f55 f55Var) {
        this.a = f55Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        od9 od9Var = this.a.y;
        od9Var.sendMessage(od9Var.obtainMessage(1, valueOf));
    }
}
