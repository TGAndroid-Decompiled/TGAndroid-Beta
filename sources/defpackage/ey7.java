package defpackage;
public final class ey7 implements k19 {
    public static final xs7 c = new xs7((byte) 4);
    public static final yr2 d = new yr2((byte) 6);
    public xe3 a;
    public volatile k19 b;

    public ey7(xs7 xs7Var, k19 k19Var) {
        this.a = xs7Var;
        this.b = k19Var;
    }

    public final void a(xe3 xe3Var) {
        k19 k19Var;
        k19 k19Var2;
        k19 k19Var3 = this.b;
        yr2 yr2Var = d;
        if (k19Var3 != yr2Var) {
            xe3Var.f(k19Var3);
            return;
        }
        synchronized (this) {
            k19Var = this.b;
            if (k19Var != yr2Var) {
                k19Var2 = k19Var;
            } else {
                this.a = new wp6(this.a, xe3Var, (byte) 11);
                k19Var2 = null;
            }
        }
        if (k19Var2 != null) {
            xe3Var.f(k19Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
