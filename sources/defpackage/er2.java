package defpackage;
public final class er2 extends gr2 {
    public final byte f;
    public final ir2 h;

    public er2(ir2 ir2Var, byte b) {
        super(ir2Var);
        this.f = b;
        this.h = ir2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        ir2 ir2Var = this.h;
        switch (b) {
            case 0:
                return ir2Var.g(i);
            case 1:
                return new hr2(ir2Var, i);
            default:
                return ir2Var.l(i);
        }
    }
}
