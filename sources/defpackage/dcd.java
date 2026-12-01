package defpackage;
public final class dcd implements zd0 {
    public final c35 a;

    public dcd(c35 c35Var) {
        this.a = c35Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        vd9 vd9Var = this.a.y;
        vd9Var.sendMessage(vd9Var.obtainMessage(1, valueOf));
    }
}
