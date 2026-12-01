package defpackage;
public final class kq2 extends mq2 {
    public final byte f;
    public final oq2 h;

    public kq2(oq2 oq2Var, byte b) {
        super(oq2Var);
        this.f = b;
        this.h = oq2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        oq2 oq2Var = this.h;
        switch (b) {
            case 0:
                return oq2Var.g(i);
            case 1:
                return new nq2(oq2Var, i);
            default:
                return oq2Var.l(i);
        }
    }
}
