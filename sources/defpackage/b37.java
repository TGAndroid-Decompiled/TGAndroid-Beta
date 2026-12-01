package defpackage;
public final class b37 implements ru2 {
    public final byte a;
    public final jp b;
    public final pd6 c;
    public final nw6 d;

    public b37(jp jpVar, pd6 pd6Var, nw6 nw6Var, byte b) {
        this.a = b;
        this.b = jpVar;
        this.c = pd6Var;
        this.d = nw6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        nw6 nw6Var = this.d;
        pd6 pd6Var = this.c;
        jp jpVar = this.b;
        d37 d37Var = (d37) obj;
        switch (b) {
            case 0:
                d37Var.u(jpVar.b, (z27) jpVar.c, pd6Var, nw6Var);
                return;
            default:
                d37Var.s(jpVar.b, (z27) jpVar.c, pd6Var, nw6Var);
                return;
        }
    }
}
