package defpackage;
public final class ar4 implements lq4 {
    public final byte a;
    public final ph9 b;

    public ar4(ph9 ph9Var, byte b) {
        this.a = b;
        this.b = ph9Var;
    }

    @Override
    public final Object c(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ph9 ph9Var = this.b;
        switch (b) {
            case 0:
                ph9Var.a = obj;
                throw new j1(this);
            default:
                ph9Var.a = obj;
                throw new j1(this);
        }
    }
}
