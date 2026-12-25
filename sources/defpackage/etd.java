package defpackage;
public final class etd implements jg0 {
    public final ec5 a;

    public etd(ec5 ec5Var) {
        this.a = ec5Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        rp9 rp9Var = this.a.y;
        rp9Var.sendMessage(rp9Var.obtainMessage(1, valueOf));
    }
}
