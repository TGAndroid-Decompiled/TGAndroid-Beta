package defpackage;
public final class tr4 implements fr4 {
    public final byte a;
    public final ug9 b;

    public tr4(ug9 ug9Var, byte b) {
        this.a = b;
        this.b = ug9Var;
    }

    @Override
    public final Object c(Object obj, uy2 uy2Var) {
        byte b = this.a;
        ug9 ug9Var = this.b;
        switch (b) {
            case 0:
                ug9Var.a = obj;
                throw new i1(this);
            default:
                ug9Var.a = obj;
                throw new i1(this);
        }
    }
}
