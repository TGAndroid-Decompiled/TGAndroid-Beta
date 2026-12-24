package defpackage;
public final class lg implements sz7 {
    public final byte a;
    public final uz7 b;
    public final uz7 c;
    public final uz7 d;

    public lg(uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3, byte b) {
        this.a = b;
        this.b = uz7Var;
        this.c = uz7Var2;
        this.d = uz7Var3;
    }

    @Override
    public final void e(uz7 uz7Var, int i) {
        byte b = this.a;
        uz7 uz7Var2 = this.d;
        uz7 uz7Var3 = this.c;
        uz7 uz7Var4 = this.b;
        switch (b) {
            case 0:
                dk.v0(uz7Var4, uz7Var3, uz7Var2);
                return;
            case 1:
                dk.v0(uz7Var4, uz7Var3, uz7Var2);
                return;
            default:
                dk.b(uz7Var4, uz7Var3, uz7Var2);
                return;
        }
    }
}
