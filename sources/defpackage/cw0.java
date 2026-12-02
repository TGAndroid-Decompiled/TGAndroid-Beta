package defpackage;
public final class cw0 implements qic {
    public final byte a;
    public final zv3 b;

    public cw0(zv3 zv3Var, byte b) {
        this.a = b;
        this.b = zv3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zv3 zv3Var = this.b;
        switch (b) {
            case 0:
                ol.u1(zv3Var);
                ol.e3((Runnable) obj, 80L);
                return;
            default:
                zv3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
