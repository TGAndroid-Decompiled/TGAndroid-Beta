package defpackage;
public final class qf implements mu7 {
    public final byte a;
    public final ou7 b;
    public final ou7 c;
    public final ou7 d;

    public qf(ou7 ou7Var, ou7 ou7Var2, ou7 ou7Var3, byte b) {
        this.a = b;
        this.b = ou7Var;
        this.c = ou7Var2;
        this.d = ou7Var3;
    }

    @Override
    public final void e(ou7 ou7Var, int i) {
        byte b = this.a;
        ou7 ou7Var2 = this.d;
        ou7 ou7Var3 = this.c;
        ou7 ou7Var4 = this.b;
        switch (b) {
            case 0:
                ij.v0(ou7Var4, ou7Var3, ou7Var2);
                return;
            case 1:
                ij.v0(ou7Var4, ou7Var3, ou7Var2);
                return;
            default:
                ij.b(ou7Var4, ou7Var3, ou7Var2);
                return;
        }
    }
}
