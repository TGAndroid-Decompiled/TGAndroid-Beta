package defpackage;
public final class ccd implements zd0 {
    public final d35 a;

    public ccd(d35 d35Var) {
        this.a = d35Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ud9 ud9Var = this.a.y;
        ud9Var.sendMessage(ud9Var.obtainMessage(1, valueOf));
    }
}
