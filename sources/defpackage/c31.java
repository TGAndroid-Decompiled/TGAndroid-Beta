package defpackage;
public final class c31 implements sv3 {
    public final byte a;
    public final f31 b;
    public final dw2 c;

    public c31(dw2 dw2Var, f31 f31Var, byte b) {
        this.a = b;
        this.c = dw2Var;
        this.b = f31Var;
    }

    @Override
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        f31 f31Var = this.b;
        dw2 dw2Var = this.c;
        switch (b) {
            case 0:
                ((dx) dw2Var).accept(Float.valueOf(f31Var.getTranslationY()));
                return;
            default:
                ((j62) dw2Var).accept(Float.valueOf(f31Var.getTranslationY()));
                return;
        }
    }
}
