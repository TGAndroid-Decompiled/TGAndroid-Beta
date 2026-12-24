package defpackage;
public final class qa8 implements ne9 {
    public static final ft7 c = new ft7((byte) 14);
    public static final ov2 d = new ov2((byte) 6);
    public fk3 a;
    public volatile ne9 b;

    public qa8(ft7 ft7Var, ne9 ne9Var) {
        this.a = ft7Var;
        this.b = ne9Var;
    }

    public final void a(fk3 fk3Var) {
        ne9 ne9Var;
        ne9 ne9Var2;
        ne9 ne9Var3 = this.b;
        ov2 ov2Var = d;
        if (ne9Var3 != ov2Var) {
            fk3Var.k(ne9Var3);
            return;
        }
        synchronized (this) {
            ne9Var = this.b;
            if (ne9Var != ov2Var) {
                ne9Var2 = ne9Var;
            } else {
                this.a = new wu6(this.a, fk3Var, (byte) 15);
                ne9Var2 = null;
            }
        }
        if (ne9Var2 != null) {
            fk3Var.k(ne9Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
