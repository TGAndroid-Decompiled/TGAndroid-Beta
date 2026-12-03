package defpackage;
public final class v21 implements tu3 {
    public final byte a;
    public final y21 b;
    public final mv2 c;

    public v21(mv2 mv2Var, y21 y21Var, byte b) {
        this.a = b;
        this.c = mv2Var;
        this.b = y21Var;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        y21 y21Var = this.b;
        mv2 mv2Var = this.c;
        switch (b) {
            case 0:
                ((tw) mv2Var).accept(Float.valueOf(y21Var.getTranslationY()));
                return;
            default:
                ((k62) mv2Var).accept(Float.valueOf(y21Var.getTranslationY()));
                return;
        }
    }
}
