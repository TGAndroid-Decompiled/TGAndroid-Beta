package defpackage;
public final class dw0 implements fkc {
    public final byte a;
    public final bw3 b;

    public dw0(bw3 bw3Var, byte b) {
        this.a = b;
        this.b = bw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bw3 bw3Var = this.b;
        switch (b) {
            case 0:
                pl.v1(bw3Var);
                pl.f3((Runnable) obj, 80L);
                return;
            default:
                bw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
