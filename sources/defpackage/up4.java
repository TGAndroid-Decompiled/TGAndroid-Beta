package defpackage;
public final class up4 implements fp4 {
    public final byte a;
    public final yd9 b;

    public up4(yd9 yd9Var, byte b) {
        this.a = b;
        this.b = yd9Var;
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        byte b = this.a;
        yd9 yd9Var = this.b;
        switch (b) {
            case 0:
                yd9Var.a = obj;
                throw new j1(this);
            default:
                yd9Var.a = obj;
                throw new j1(this);
        }
    }
}
