package defpackage;
public final class ur4 implements gr4 {
    public final byte a;
    public final mi9 b;

    public ur4(mi9 mi9Var, byte b) {
        this.a = b;
        this.b = mi9Var;
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        byte b = this.a;
        mi9 mi9Var = this.b;
        switch (b) {
            case 0:
                mi9Var.a = obj;
                throw new i1(this);
            default:
                mi9Var.a = obj;
                throw new i1(this);
        }
    }
}
