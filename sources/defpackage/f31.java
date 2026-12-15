package defpackage;
public final class f31 implements qv3 {
    public final byte a;
    public final i31 b;
    public final fw2 c;

    public f31(fw2 fw2Var, i31 i31Var, byte b) {
        this.a = b;
        this.c = fw2Var;
        this.b = i31Var;
    }

    @Override
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        i31 i31Var = this.b;
        fw2 fw2Var = this.c;
        switch (b) {
            case 0:
                ((dx) fw2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                return;
            default:
                ((p62) fw2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                return;
        }
    }
}
