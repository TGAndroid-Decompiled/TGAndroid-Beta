package defpackage;
public final class jhd implements ye0 {
    public final i65 a;

    public jhd(i65 i65Var) {
        this.a = i65Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ai9 ai9Var = this.a.y;
        ai9Var.sendMessage(ai9Var.obtainMessage(1, valueOf));
    }
}
