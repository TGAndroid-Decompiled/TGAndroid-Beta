package defpackage;
public final class r41 implements gz3 {
    public final byte a;
    public final u41 b;
    public final gy2 c;

    public r41(gy2 gy2Var, u41 u41Var, byte b) {
        this.a = b;
        this.c = gy2Var;
        this.b = u41Var;
    }

    @Override
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        u41 u41Var = this.b;
        gy2 gy2Var = this.c;
        switch (b) {
            case 0:
                ((ey) gy2Var).accept(Float.valueOf(u41Var.getTranslationY()));
                return;
            default:
                ((h82) gy2Var).accept(Float.valueOf(u41Var.getTranslationY()));
                return;
        }
    }
}
