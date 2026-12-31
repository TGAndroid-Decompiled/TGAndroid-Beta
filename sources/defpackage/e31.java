package defpackage;
public final class e31 implements qu3 {
    public final byte a;
    public final h31 b;
    public final au2 c;

    public e31(au2 au2Var, h31 h31Var, byte b) {
        this.a = b;
        this.c = au2Var;
        this.b = h31Var;
    }

    @Override
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        h31 h31Var = this.b;
        au2 au2Var = this.c;
        switch (b) {
            case 0:
                ((lx) au2Var).accept(Float.valueOf(h31Var.getTranslationY()));
                return;
            default:
                ((e52) au2Var).accept(Float.valueOf(h31Var.getTranslationY()));
                return;
        }
    }
}
