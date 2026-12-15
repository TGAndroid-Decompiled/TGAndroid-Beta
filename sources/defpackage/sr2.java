package defpackage;
public final class sr2 extends ur2 {
    public final byte f;
    public final wr2 h;

    public sr2(wr2 wr2Var, byte b) {
        super(wr2Var);
        this.f = b;
        this.h = wr2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        wr2 wr2Var = this.h;
        switch (b) {
            case 0:
                return wr2Var.g(i);
            case 1:
                return new vr2(wr2Var, i);
            default:
                return wr2Var.l(i);
        }
    }
}
