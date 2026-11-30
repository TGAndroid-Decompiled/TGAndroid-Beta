package defpackage;
public final class fo4 implements pn4 {
    public final byte a;
    public final ec9 b;

    public fo4(ec9 ec9Var, byte b) {
        this.a = b;
        this.b = ec9Var;
    }

    @Override
    public final Object c(Object obj, kx2 kx2Var) {
        byte b = this.a;
        ec9 ec9Var = this.b;
        switch (b) {
            case 0:
                ec9Var.a = obj;
                throw new j1(this);
            default:
                ec9Var.a = obj;
                throw new j1(this);
        }
    }
}
