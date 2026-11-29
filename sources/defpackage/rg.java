package defpackage;
public final class rg implements ls7 {
    public final byte a;
    public final ns7 b;
    public final ns7 c;
    public final ns7 d;

    public rg(ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, byte b) {
        this.a = b;
        this.b = ns7Var;
        this.c = ns7Var2;
        this.d = ns7Var3;
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
        byte b = this.a;
        ns7 ns7Var2 = this.d;
        ns7 ns7Var3 = this.c;
        ns7 ns7Var4 = this.b;
        switch (b) {
            case 0:
                jk.v0(ns7Var4, ns7Var3, ns7Var2);
                return;
            case 1:
                jk.v0(ns7Var4, ns7Var3, ns7Var2);
                return;
            default:
                jk.b(ns7Var4, ns7Var3, ns7Var2);
                return;
        }
    }
}
