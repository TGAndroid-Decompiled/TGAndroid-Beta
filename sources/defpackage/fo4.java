package defpackage;
public final class fo4 implements qn4 {
    public final byte a;
    public final hb9 b;

    public fo4(hb9 hb9Var, byte b) {
        this.a = b;
        this.b = hb9Var;
    }

    @Override
    public final Object c(Object obj, fy2 fy2Var) {
        byte b = this.a;
        hb9 hb9Var = this.b;
        switch (b) {
            case 0:
                hb9Var.a = obj;
                throw new j1(this);
            default:
                hb9Var.a = obj;
                throw new j1(this);
        }
    }
}
