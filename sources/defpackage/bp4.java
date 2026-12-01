package defpackage;
public final class bp4 implements mo4 {
    public final byte a;
    public final fd9 b;

    public bp4(fd9 fd9Var, byte b) {
        this.a = b;
        this.b = fd9Var;
    }

    @Override
    public final Object c(Object obj, dy2 dy2Var) {
        byte b = this.a;
        fd9 fd9Var = this.b;
        switch (b) {
            case 0:
                fd9Var.a = obj;
                throw new j1(this);
            default:
                fd9Var.a = obj;
                throw new j1(this);
        }
    }
}
