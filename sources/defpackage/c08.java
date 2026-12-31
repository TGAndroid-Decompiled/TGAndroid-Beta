package defpackage;
public final class c08 implements x19 {
    public static final xi7 c = new xi7((byte) 13);
    public static final cr2 d = new cr2((byte) 6);
    public lf3 a;
    public volatile x19 b;

    public c08(xi7 xi7Var, x19 x19Var) {
        this.a = xi7Var;
        this.b = x19Var;
    }

    public final void a(lf3 lf3Var) {
        x19 x19Var;
        x19 x19Var2;
        x19 x19Var3 = this.b;
        cr2 cr2Var = d;
        if (x19Var3 != cr2Var) {
            lf3Var.g(x19Var3);
            return;
        }
        synchronized (this) {
            x19Var = this.b;
            if (x19Var != cr2Var) {
                x19Var2 = x19Var;
            } else {
                this.a = new jk6(this.a, lf3Var, (byte) 16);
                x19Var2 = null;
            }
        }
        if (x19Var2 != null) {
            lf3Var.g(x19Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
