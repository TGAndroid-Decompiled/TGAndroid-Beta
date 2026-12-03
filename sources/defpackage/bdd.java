package defpackage;
public final class bdd implements ne0 {
    public final y35 a;

    public bdd(y35 y35Var) {
        this.a = y35Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        le9 le9Var = this.a.y;
        le9Var.sendMessage(le9Var.obtainMessage(1, valueOf));
    }
}
