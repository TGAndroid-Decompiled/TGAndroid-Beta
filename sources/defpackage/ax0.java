package defpackage;
public final class ax0 implements yvc {
    public final byte a;
    public final lz3 b;

    public ax0(lz3 lz3Var, byte b) {
        this.a = b;
        this.b = lz3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        lz3 lz3Var = this.b;
        switch (b) {
            case 0:
                cm.w1(lz3Var);
                cm.g3((Runnable) obj, 80L);
                return;
            default:
                lz3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
