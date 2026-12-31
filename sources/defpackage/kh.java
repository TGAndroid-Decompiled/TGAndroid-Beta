package defpackage;
public final class kh implements tv7 {
    public final byte a;
    public final vv7 b;
    public final vv7 c;
    public final vv7 d;

    public kh(vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, byte b) {
        this.a = b;
        this.b = vv7Var;
        this.c = vv7Var2;
        this.d = vv7Var3;
    }

    @Override
    public final void f(vv7 vv7Var, int i) {
        byte b = this.a;
        vv7 vv7Var2 = this.d;
        vv7 vv7Var3 = this.c;
        vv7 vv7Var4 = this.b;
        switch (b) {
            case 0:
                sk.v0(vv7Var4, vv7Var3, vv7Var2);
                return;
            case 1:
                sk.v0(vv7Var4, vv7Var3, vv7Var2);
                return;
            default:
                sk.b(vv7Var4, vv7Var3, vv7Var2);
                return;
        }
    }
}
