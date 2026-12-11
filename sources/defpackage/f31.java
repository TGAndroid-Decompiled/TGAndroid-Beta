package defpackage;
public final class f31 implements av3 {
    public final byte a;
    public final i31 b;
    public final tv2 c;

    public f31(tv2 tv2Var, i31 i31Var, byte b) {
        this.a = b;
        this.c = tv2Var;
        this.b = i31Var;
    }

    @Override
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        i31 i31Var = this.b;
        tv2 tv2Var = this.c;
        switch (b) {
            case 0:
                ((cx) tv2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                return;
            default:
                ((p62) tv2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                return;
        }
    }
}
