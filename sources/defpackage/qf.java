package defpackage;
public final class qf implements ju7 {
    public final byte a;
    public final lu7 b;
    public final lu7 c;
    public final lu7 d;

    public qf(lu7 lu7Var, lu7 lu7Var2, lu7 lu7Var3, byte b) {
        this.a = b;
        this.b = lu7Var;
        this.c = lu7Var2;
        this.d = lu7Var3;
    }

    @Override
    public final void e(lu7 lu7Var, int i) {
        byte b = this.a;
        lu7 lu7Var2 = this.d;
        lu7 lu7Var3 = this.c;
        lu7 lu7Var4 = this.b;
        switch (b) {
            case 0:
                ij.v0(lu7Var4, lu7Var3, lu7Var2);
                return;
            case 1:
                ij.v0(lu7Var4, lu7Var3, lu7Var2);
                return;
            default:
                ij.b(lu7Var4, lu7Var3, lu7Var2);
                return;
        }
    }
}
