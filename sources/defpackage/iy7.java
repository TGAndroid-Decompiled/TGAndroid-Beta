package defpackage;
public final class iy7 implements o19 {
    public static final bt7 c = new bt7((byte) 4);
    public static final yr2 d = new yr2((byte) 6);
    public xe3 a;
    public volatile o19 b;

    public iy7(bt7 bt7Var, o19 o19Var) {
        this.a = bt7Var;
        this.b = o19Var;
    }

    public final void a(xe3 xe3Var) {
        o19 o19Var;
        o19 o19Var2;
        o19 o19Var3 = this.b;
        yr2 yr2Var = d;
        if (o19Var3 != yr2Var) {
            xe3Var.i(o19Var3);
            return;
        }
        synchronized (this) {
            o19Var = this.b;
            if (o19Var != yr2Var) {
                o19Var2 = o19Var;
            } else {
                this.a = new wp6(this.a, xe3Var, (byte) 11);
                o19Var2 = null;
            }
        }
        if (o19Var2 != null) {
            xe3Var.i(o19Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
