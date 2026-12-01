package defpackage;
public final class cp4 implements no4 {
    public final byte a;
    public final id9 b;

    public cp4(id9 id9Var, byte b) {
        this.a = b;
        this.b = id9Var;
    }

    @Override
    public final Object c(Object obj, dy2 dy2Var) {
        byte b = this.a;
        id9 id9Var = this.b;
        switch (b) {
            case 0:
                id9Var.a = obj;
                throw new j1(this);
            default:
                id9Var.a = obj;
                throw new j1(this);
        }
    }
}
