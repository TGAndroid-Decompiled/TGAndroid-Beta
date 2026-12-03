package defpackage;
public final class bdd implements me0 {
    public final w35 a;

    public bdd(w35 w35Var) {
        this.a = w35Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ke9 ke9Var = this.a.y;
        ke9Var.sendMessage(ke9Var.obtainMessage(1, valueOf));
    }
}
