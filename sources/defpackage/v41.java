package defpackage;
public final class v41 implements kz3 {
    public final byte a;
    public final y41 b;
    public final my2 c;

    public v41(my2 my2Var, y41 y41Var, byte b) {
        this.a = b;
        this.c = my2Var;
        this.b = y41Var;
    }

    @Override
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        y41 y41Var = this.b;
        my2 my2Var = this.c;
        switch (b) {
            case 0:
                ((gy) my2Var).accept(Float.valueOf(y41Var.getTranslationY()));
                return;
            default:
                ((m82) my2Var).accept(Float.valueOf(y41Var.getTranslationY()));
                return;
        }
    }
}
