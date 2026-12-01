package defpackage;
public final class qf implements nu7 {
    public final byte a;
    public final pu7 b;
    public final pu7 c;
    public final pu7 d;

    public qf(pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3, byte b) {
        this.a = b;
        this.b = pu7Var;
        this.c = pu7Var2;
        this.d = pu7Var3;
    }

    @Override
    public final void e(pu7 pu7Var, int i) {
        byte b = this.a;
        pu7 pu7Var2 = this.d;
        pu7 pu7Var3 = this.c;
        pu7 pu7Var4 = this.b;
        switch (b) {
            case 0:
                ij.v0(pu7Var4, pu7Var3, pu7Var2);
                return;
            case 1:
                ij.v0(pu7Var4, pu7Var3, pu7Var2);
                return;
            default:
                ij.b(pu7Var4, pu7Var3, pu7Var2);
                return;
        }
    }
}
