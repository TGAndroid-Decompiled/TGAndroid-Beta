package defpackage;
public final class d4g implements nf0 {
    public final z75 a;

    public d4g(z75 z75Var) {
        this.a = z75Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        gh9 gh9Var = this.a.y;
        gh9Var.sendMessage(gh9Var.obtainMessage(1, valueOf));
    }
}
