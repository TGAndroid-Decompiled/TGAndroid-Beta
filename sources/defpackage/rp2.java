package defpackage;
public final class rp2 extends tp2 {
    public final byte f;
    public final vp2 h;

    public rp2(vp2 vp2Var, byte b) {
        super(vp2Var);
        this.f = b;
        this.h = vp2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        vp2 vp2Var = this.h;
        switch (b) {
            case 0:
                return vp2Var.g(i);
            case 1:
                return new up2(vp2Var, i);
            default:
                return vp2Var.l(i);
        }
    }
}
