package defpackage;
public final class kq4 implements vp4 {
    public final byte a;
    public final jg9 b;

    public kq4(jg9 jg9Var, byte b) {
        this.a = b;
        this.b = jg9Var;
    }

    @Override
    public final Object c(Object obj, dz2 dz2Var) {
        byte b = this.a;
        jg9 jg9Var = this.b;
        switch (b) {
            case 0:
                jg9Var.a = obj;
                throw new j1(this);
            default:
                jg9Var.a = obj;
                throw new j1(this);
        }
    }
}
