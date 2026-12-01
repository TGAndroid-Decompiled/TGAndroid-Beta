package defpackage;
public final class bp4 implements mo4 {
    public final byte a;
    public final jd9 b;

    public bp4(jd9 jd9Var, byte b) {
        this.a = b;
        this.b = jd9Var;
    }

    @Override
    public final Object c(Object obj, dy2 dy2Var) {
        byte b = this.a;
        jd9 jd9Var = this.b;
        switch (b) {
            case 0:
                jd9Var.a = obj;
                throw new j1(this);
            default:
                jd9Var.a = obj;
                throw new j1(this);
        }
    }
}
