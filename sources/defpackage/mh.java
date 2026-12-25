package defpackage;
public final class mh implements r58 {
    public final byte a;
    public final t58 b;
    public final t58 c;
    public final t58 d;

    public mh(t58 t58Var, t58 t58Var2, t58 t58Var3, byte b) {
        this.a = b;
        this.b = t58Var;
        this.c = t58Var2;
        this.d = t58Var3;
    }

    @Override
    public final void g(t58 t58Var, int i) {
        byte b = this.a;
        t58 t58Var2 = this.d;
        t58 t58Var3 = this.c;
        t58 t58Var4 = this.b;
        switch (b) {
            case 0:
                el.v0(t58Var4, t58Var3, t58Var2);
                return;
            case 1:
                el.v0(t58Var4, t58Var3, t58Var2);
                return;
            default:
                el.b(t58Var4, t58Var3, t58Var2);
                return;
        }
    }
}
