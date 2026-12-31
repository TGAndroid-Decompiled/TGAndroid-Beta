package defpackage;
public final class op2 extends qp2 {
    public final byte f;
    public final sp2 h;

    public op2(sp2 sp2Var, byte b) {
        super(sp2Var);
        this.f = b;
        this.h = sp2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        sp2 sp2Var = this.h;
        switch (b) {
            case 0:
                return sp2Var.g(i);
            case 1:
                return new rp2(sp2Var, i);
            default:
                return sp2Var.l(i);
        }
    }
}
