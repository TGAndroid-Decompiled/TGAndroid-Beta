package defpackage;
public final class mw0 implements xmc {
    public final byte a;
    public final xw3 b;

    public mw0(xw3 xw3Var, byte b) {
        this.a = b;
        this.b = xw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xw3 xw3Var = this.b;
        switch (b) {
            case 0:
                bm.w1(xw3Var);
                bm.g3((Runnable) obj, 80L);
                return;
            default:
                xw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
