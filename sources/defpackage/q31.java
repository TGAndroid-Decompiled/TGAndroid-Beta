package defpackage;
public final class q31 implements gw3 {
    public final byte a;
    public final t31 b;
    public final pv2 c;

    public q31(pv2 pv2Var, t31 t31Var, byte b) {
        this.a = b;
        this.c = pv2Var;
        this.b = t31Var;
    }

    @Override
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        t31 t31Var = this.b;
        pv2 pv2Var = this.c;
        switch (b) {
            case 0:
                ((px) pv2Var).accept(Float.valueOf(t31Var.getTranslationY()));
                return;
            default:
                ((i62) pv2Var).accept(Float.valueOf(t31Var.getTranslationY()));
                return;
        }
    }
}
