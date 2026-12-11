package defpackage;
public final class mw0 implements xkc {
    public final byte a;
    public final hw3 b;

    public mw0(hw3 hw3Var, byte b) {
        this.a = b;
        this.b = hw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hw3 hw3Var = this.b;
        switch (b) {
            case 0:
                am.w1(hw3Var);
                am.g3((Runnable) obj, 80L);
                return;
            default:
                hw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
