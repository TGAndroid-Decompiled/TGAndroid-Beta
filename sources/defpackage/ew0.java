package defpackage;
public final class ew0 implements rfc {
    public final byte a;
    public final gv3 b;

    public ew0(gv3 gv3Var, byte b) {
        this.a = b;
        this.b = gv3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gv3 gv3Var = this.b;
        switch (b) {
            case 0:
                hm.t1(gv3Var);
                hm.d3((Runnable) obj, 80L);
                return;
            default:
                gv3Var.H(((Integer) obj).intValue());
                return;
        }
    }
}
