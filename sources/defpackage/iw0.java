package defpackage;
public final class iw0 implements cqc {
    public final byte a;
    public final zw3 b;

    public iw0(zw3 zw3Var, byte b) {
        this.a = b;
        this.b = zw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zw3 zw3Var = this.b;
        switch (b) {
            case 0:
                bm.x1(zw3Var);
                bm.h3((Runnable) obj, 80L);
                return;
            default:
                zw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
