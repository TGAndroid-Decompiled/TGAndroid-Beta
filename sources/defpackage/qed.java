package defpackage;
public final class qed implements ne0 {
    public final g45 a;

    public qed(g45 g45Var) {
        this.a = g45Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        qf9 qf9Var = this.a.y;
        qf9Var.sendMessage(qf9Var.obtainMessage(1, valueOf));
    }
}
