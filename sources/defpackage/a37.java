package defpackage;
public final class a37 implements ru2 {
    public final byte a;
    public final jp b;
    public final od6 c;
    public final mw6 d;

    public a37(jp jpVar, od6 od6Var, mw6 mw6Var, byte b) {
        this.a = b;
        this.b = jpVar;
        this.c = od6Var;
        this.d = mw6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        mw6 mw6Var = this.d;
        od6 od6Var = this.c;
        jp jpVar = this.b;
        c37 c37Var = (c37) obj;
        switch (b) {
            case 0:
                c37Var.u(jpVar.b, (y27) jpVar.c, od6Var, mw6Var);
                return;
            default:
                c37Var.s(jpVar.b, (y27) jpVar.c, od6Var, mw6Var);
                return;
        }
    }
}
