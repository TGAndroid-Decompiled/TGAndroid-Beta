package defpackage;
public final class ip4 implements uo4 {
    public final byte a;
    public final cd9 b;

    public ip4(cd9 cd9Var, byte b) {
        this.a = b;
        this.b = cd9Var;
    }

    @Override
    public final Object c(Object obj, hx2 hx2Var) {
        byte b = this.a;
        cd9 cd9Var = this.b;
        switch (b) {
            case 0:
                cd9Var.a = obj;
                throw new i1(this);
            default:
                cd9Var.a = obj;
                throw new i1(this);
        }
    }
}
