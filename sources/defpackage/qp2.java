package defpackage;
public final class qp2 extends sp2 {
    public final byte f;
    public final up2 h;

    public qp2(up2 up2Var, byte b) {
        super(up2Var);
        this.f = b;
        this.h = up2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        up2 up2Var = this.h;
        switch (b) {
            case 0:
                return up2Var.g(i);
            case 1:
                return new tp2(up2Var, i);
            default:
                return up2Var.l(i);
        }
    }
}
