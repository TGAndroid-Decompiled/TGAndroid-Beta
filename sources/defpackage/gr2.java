package defpackage;
public final class gr2 extends ir2 {
    public final byte f;
    public final kr2 h;

    public gr2(kr2 kr2Var, byte b) {
        super(kr2Var);
        this.f = b;
        this.h = kr2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        kr2 kr2Var = this.h;
        switch (b) {
            case 0:
                return kr2Var.g(i);
            case 1:
                return new jr2(kr2Var, i);
            default:
                return kr2Var.l(i);
        }
    }
}
