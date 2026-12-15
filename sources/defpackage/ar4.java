package defpackage;
public final class ar4 implements lq4 {
    public final byte a;
    public final rh9 b;

    public ar4(rh9 rh9Var, byte b) {
        this.a = b;
        this.b = rh9Var;
    }

    @Override
    public final Object c(Object obj, qz2 qz2Var) {
        byte b = this.a;
        rh9 rh9Var = this.b;
        switch (b) {
            case 0:
                rh9Var.a = obj;
                throw new j1(this);
            default:
                rh9Var.a = obj;
                throw new j1(this);
        }
    }
}
