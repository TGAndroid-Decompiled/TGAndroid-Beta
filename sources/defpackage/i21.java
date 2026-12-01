package defpackage;
public final class i21 implements zt3 {
    public final byte a;
    public final l21 b;
    public final su2 c;

    public i21(su2 su2Var, l21 l21Var, byte b) {
        this.a = b;
        this.c = su2Var;
        this.b = l21Var;
    }

    @Override
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        l21 l21Var = this.b;
        su2 su2Var = this.c;
        switch (b) {
            case 0:
                ((fw) su2Var).accept(Float.valueOf(l21Var.getTranslationY()));
                return;
            default:
                ((w52) su2Var).accept(Float.valueOf(l21Var.getTranslationY()));
                return;
        }
    }
}
