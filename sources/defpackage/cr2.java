package defpackage;
public final class cr2 extends er2 {
    public final byte f;
    public final gr2 h;

    public cr2(gr2 gr2Var, byte b) {
        super(gr2Var);
        this.f = b;
        this.h = gr2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        gr2 gr2Var = this.h;
        switch (b) {
            case 0:
                return gr2Var.g(i);
            case 1:
                return new fr2(gr2Var, i);
            default:
                return gr2Var.l(i);
        }
    }
}
