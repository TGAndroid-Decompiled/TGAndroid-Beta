package defpackage;
public final class a31 implements yu3 {
    public final byte a;
    public final d31 b;
    public final pv2 c;

    public a31(pv2 pv2Var, d31 d31Var, byte b) {
        this.a = b;
        this.c = pv2Var;
        this.b = d31Var;
    }

    @Override
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        d31 d31Var = this.b;
        pv2 pv2Var = this.c;
        switch (b) {
            case 0:
                ((yw) pv2Var).accept(Float.valueOf(d31Var.getTranslationY()));
                return;
            default:
                ((o62) pv2Var).accept(Float.valueOf(d31Var.getTranslationY()));
                return;
        }
    }
}
