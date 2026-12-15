package defpackage;
public final class b67 implements ew2 {
    public final byte a;
    public final kq b;
    public final bh6 c;
    public final oz6 d;

    public b67(kq kqVar, bh6 bh6Var, oz6 oz6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = bh6Var;
        this.d = oz6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        oz6 oz6Var = this.d;
        bh6 bh6Var = this.c;
        kq kqVar = this.b;
        d67 d67Var = (d67) obj;
        switch (b) {
            case 0:
                d67Var.u(kqVar.b, (z57) kqVar.c, bh6Var, oz6Var);
                return;
            default:
                d67Var.s(kqVar.b, (z57) kqVar.c, bh6Var, oz6Var);
                return;
        }
    }
}
