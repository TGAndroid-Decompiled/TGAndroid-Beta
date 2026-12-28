package defpackage;
public final class ih implements uy7 {
    public final byte a;
    public final wy7 b;
    public final wy7 c;
    public final wy7 d;

    public ih(wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, byte b) {
        this.a = b;
        this.b = wy7Var;
        this.c = wy7Var2;
        this.d = wy7Var3;
    }

    @Override
    public final void f(wy7 wy7Var, int i) {
        byte b = this.a;
        wy7 wy7Var2 = this.d;
        wy7 wy7Var3 = this.c;
        wy7 wy7Var4 = this.b;
        switch (b) {
            case 0:
                qk.v0(wy7Var4, wy7Var3, wy7Var2);
                return;
            case 1:
                qk.v0(wy7Var4, wy7Var3, wy7Var2);
                return;
            default:
                qk.b(wy7Var4, wy7Var3, wy7Var2);
                return;
        }
    }
}
