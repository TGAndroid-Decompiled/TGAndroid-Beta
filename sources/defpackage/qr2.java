package defpackage;
public final class qr2 extends sr2 {
    public final byte f;
    public final ur2 h;

    public qr2(ur2 ur2Var, byte b) {
        super(ur2Var);
        this.f = b;
        this.h = ur2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        ur2 ur2Var = this.h;
        switch (b) {
            case 0:
                return ur2Var.g(i);
            case 1:
                return new tr2(ur2Var, i);
            default:
                return ur2Var.l(i);
        }
    }
}
