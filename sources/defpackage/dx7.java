package defpackage;
public final class dx7 implements k09 {
    public static final xr7 c = new xr7((byte) 4);
    public static final fr2 d = new fr2((byte) 6);
    public ce3 a;
    public volatile k09 b;

    public dx7(xr7 xr7Var, k09 k09Var) {
        this.a = xr7Var;
        this.b = k09Var;
    }

    public final void a(ce3 ce3Var) {
        k09 k09Var;
        k09 k09Var2;
        k09 k09Var3 = this.b;
        fr2 fr2Var = d;
        if (k09Var3 != fr2Var) {
            ce3Var.i(k09Var3);
            return;
        }
        synchronized (this) {
            k09Var = this.b;
            if (k09Var != fr2Var) {
                k09Var2 = k09Var;
            } else {
                this.a = new yo6(this.a, ce3Var, (byte) 11);
                k09Var2 = null;
            }
        }
        if (k09Var2 != null) {
            ce3Var.i(k09Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
