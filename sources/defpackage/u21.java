package defpackage;
public final class u21 implements su3 {
    public final byte a;
    public final x21 b;
    public final lv2 c;

    public u21(lv2 lv2Var, x21 x21Var, byte b) {
        this.a = b;
        this.c = lv2Var;
        this.b = x21Var;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        x21 x21Var = this.b;
        lv2 lv2Var = this.c;
        switch (b) {
            case 0:
                ((sw) lv2Var).accept(Float.valueOf(x21Var.getTranslationY()));
                return;
            default:
                ((j62) lv2Var).accept(Float.valueOf(x21Var.getTranslationY()));
                return;
        }
    }
}
