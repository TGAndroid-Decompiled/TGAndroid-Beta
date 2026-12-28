package defpackage;
public final class p31 implements fw3 {
    public final byte a;
    public final s31 b;
    public final ov2 c;

    public p31(ov2 ov2Var, s31 s31Var, byte b) {
        this.a = b;
        this.c = ov2Var;
        this.b = s31Var;
    }

    @Override
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        s31 s31Var = this.b;
        ov2 ov2Var = this.c;
        switch (b) {
            case 0:
                ((px) ov2Var).accept(Float.valueOf(s31Var.getTranslationY()));
                return;
            default:
                ((h62) ov2Var).accept(Float.valueOf(s31Var.getTranslationY()));
                return;
        }
    }
}
