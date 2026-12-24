package defpackage;
public final class lh1 implements z0d {
    public final byte a;
    public final t95 b;

    public lh1(t95 t95Var, byte b) {
        this.a = b;
        this.b = t95Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t95 t95Var = this.b;
        switch (b) {
            case 0:
                t95Var.flush();
                return;
            default:
                t95Var.b();
                return;
        }
    }
}
