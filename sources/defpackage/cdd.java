package defpackage;
public final class cdd implements me0 {
    public final x35 a;

    public cdd(x35 x35Var) {
        this.a = x35Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        le9 le9Var = this.a.y;
        le9Var.sendMessage(le9Var.obtainMessage(1, valueOf));
    }
}
