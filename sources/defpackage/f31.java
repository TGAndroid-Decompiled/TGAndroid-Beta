package defpackage;
public final class f31 implements cv3 {
    public final byte a;
    public final i31 b;
    public final vv2 c;

    public f31(vv2 vv2Var, i31 i31Var, byte b) {
        this.a = b;
        this.c = vv2Var;
        this.b = i31Var;
    }

    @Override
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        i31 i31Var = this.b;
        vv2 vv2Var = this.c;
        switch (b) {
            case 0:
                ((dx) vv2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                return;
            default:
                ((s62) vv2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                return;
        }
    }
}
