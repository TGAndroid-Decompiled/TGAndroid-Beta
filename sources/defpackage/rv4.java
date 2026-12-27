package defpackage;
public final class rv4 implements dv4 {
    public final byte a;
    public final zp9 b;

    public rv4(zp9 zp9Var, byte b) {
        this.a = b;
        this.b = zp9Var;
    }

    @Override
    public final Object c(Object obj, p13 p13Var) {
        byte b = this.a;
        zp9 zp9Var = this.b;
        switch (b) {
            case 0:
                zp9Var.a = obj;
                throw new i1(this);
            default:
                zp9Var.a = obj;
                throw new i1(this);
        }
    }
}
