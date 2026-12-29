package defpackage;
public final class ih implements a08 {
    public final byte a;
    public final c08 b;
    public final c08 c;
    public final c08 d;

    public ih(c08 c08Var, c08 c08Var2, c08 c08Var3, byte b) {
        this.a = b;
        this.b = c08Var;
        this.c = c08Var2;
        this.d = c08Var3;
    }

    @Override
    public final void f(c08 c08Var, int i) {
        byte b = this.a;
        c08 c08Var2 = this.d;
        c08 c08Var3 = this.c;
        c08 c08Var4 = this.b;
        switch (b) {
            case 0:
                qk.v0(c08Var4, c08Var3, c08Var2);
                return;
            case 1:
                qk.v0(c08Var4, c08Var3, c08Var2);
                return;
            default:
                qk.b(c08Var4, c08Var3, c08Var2);
                return;
        }
    }
}
