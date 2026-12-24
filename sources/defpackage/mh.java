package defpackage;
public final class mh implements f68 {
    public final byte a;
    public final h68 b;
    public final h68 c;
    public final h68 d;

    public mh(h68 h68Var, h68 h68Var2, h68 h68Var3, byte b) {
        this.a = b;
        this.b = h68Var;
        this.c = h68Var2;
        this.d = h68Var3;
    }

    @Override
    public final void g(h68 h68Var, int i) {
        byte b = this.a;
        h68 h68Var2 = this.d;
        h68 h68Var3 = this.c;
        h68 h68Var4 = this.b;
        switch (b) {
            case 0:
                el.v0(h68Var4, h68Var3, h68Var2);
                return;
            case 1:
                el.v0(h68Var4, h68Var3, h68Var2);
                return;
            default:
                el.b(h68Var4, h68Var3, h68Var2);
                return;
        }
    }
}
