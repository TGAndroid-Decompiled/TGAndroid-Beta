package defpackage;
public final class lhd implements ye0 {
    public final j65 a;

    public lhd(j65 j65Var) {
        this.a = j65Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        bi9 bi9Var = this.a.y;
        bi9Var.sendMessage(bi9Var.obtainMessage(1, valueOf));
    }
}
