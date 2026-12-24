package defpackage;
public final class au2 extends cu2 {
    public final byte f;
    public final eu2 h;

    public au2(eu2 eu2Var, byte b) {
        super(eu2Var);
        this.f = b;
        this.h = eu2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        eu2 eu2Var = this.h;
        switch (b) {
            case 0:
                return eu2Var.g(i);
            case 1:
                return new du2(eu2Var, i);
            default:
                return eu2Var.l(i);
        }
    }
}
