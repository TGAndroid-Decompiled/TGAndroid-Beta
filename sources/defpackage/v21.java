package defpackage;
public final class v21 implements uu3 {
    public final byte a;
    public final y21 b;
    public final lv2 c;

    public v21(lv2 lv2Var, y21 y21Var, byte b) {
        this.a = b;
        this.c = lv2Var;
        this.b = y21Var;
    }

    @Override
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        y21 y21Var = this.b;
        lv2 lv2Var = this.c;
        switch (b) {
            case 0:
                ((tw) lv2Var).accept(Float.valueOf(y21Var.getTranslationY()));
                return;
            default:
                ((j62) lv2Var).accept(Float.valueOf(y21Var.getTranslationY()));
                return;
        }
    }
}
