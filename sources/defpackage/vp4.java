package defpackage;
public final class vp4 implements gp4 {
    public final byte a;
    public final zd9 b;

    public vp4(zd9 zd9Var, byte b) {
        this.a = b;
        this.b = zd9Var;
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        byte b = this.a;
        zd9 zd9Var = this.b;
        switch (b) {
            case 0:
                zd9Var.a = obj;
                throw new j1(this);
            default:
                zd9Var.a = obj;
                throw new j1(this);
        }
    }
}
