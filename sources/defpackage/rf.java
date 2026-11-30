package defpackage;
public final class rf implements it7 {
    public final byte a;
    public final kt7 b;
    public final kt7 c;
    public final kt7 d;

    public rf(kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3, byte b) {
        this.a = b;
        this.b = kt7Var;
        this.c = kt7Var2;
        this.d = kt7Var3;
    }

    @Override
    public final void e(kt7 kt7Var, int i) {
        byte b = this.a;
        kt7 kt7Var2 = this.d;
        kt7 kt7Var3 = this.c;
        kt7 kt7Var4 = this.b;
        switch (b) {
            case 0:
                jj.v0(kt7Var4, kt7Var3, kt7Var2);
                return;
            case 1:
                jj.v0(kt7Var4, kt7Var3, kt7Var2);
                return;
            default:
                jj.b(kt7Var4, kt7Var3, kt7Var2);
                return;
        }
    }
}
