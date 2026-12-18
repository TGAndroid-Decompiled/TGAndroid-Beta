package defpackage;
public final class mg implements q48 {
    public final byte a;
    public final s48 b;
    public final s48 c;
    public final s48 d;

    public mg(s48 s48Var, s48 s48Var2, s48 s48Var3, byte b) {
        this.a = b;
        this.b = s48Var;
        this.c = s48Var2;
        this.d = s48Var3;
    }

    @Override
    public final void h(s48 s48Var, int i) {
        byte b = this.a;
        s48 s48Var2 = this.d;
        s48 s48Var3 = this.c;
        s48 s48Var4 = this.b;
        switch (b) {
            case 0:
                ek.v0(s48Var4, s48Var3, s48Var2);
                return;
            case 1:
                ek.v0(s48Var4, s48Var3, s48Var2);
                return;
            default:
                ek.b(s48Var4, s48Var3, s48Var2);
                return;
        }
    }
}
