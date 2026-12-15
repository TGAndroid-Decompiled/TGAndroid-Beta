package defpackage;
public final class lg implements jy7 {
    public final byte a;
    public final ly7 b;
    public final ly7 c;
    public final ly7 d;

    public lg(ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3, byte b) {
        this.a = b;
        this.b = ly7Var;
        this.c = ly7Var2;
        this.d = ly7Var3;
    }

    @Override
    public final void k(ly7 ly7Var, int i) {
        byte b = this.a;
        ly7 ly7Var2 = this.d;
        ly7 ly7Var3 = this.c;
        ly7 ly7Var4 = this.b;
        switch (b) {
            case 0:
                dk.v0(ly7Var4, ly7Var3, ly7Var2);
                return;
            case 1:
                dk.v0(ly7Var4, ly7Var3, ly7Var2);
                return;
            default:
                dk.b(ly7Var4, ly7Var3, ly7Var2);
                return;
        }
    }
}
