package defpackage;
public final class ao4 implements kn4 {
    public final byte a;
    public final xa9 b;

    public ao4(xa9 xa9Var, byte b) {
        this.a = b;
        this.b = xa9Var;
    }

    @Override
    public final Object c(Object obj, ix2 ix2Var) {
        byte b = this.a;
        xa9 xa9Var = this.b;
        switch (b) {
            case 0:
                xa9Var.a = obj;
                throw new j1(this);
            default:
                xa9Var.a = obj;
                throw new j1(this);
        }
    }
}
