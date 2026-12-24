package defpackage;
public final class d48 implements x79 {
    public static final ut7 c = new ut7((byte) 9);
    public static final et2 d = new et2((byte) 6);
    public jg3 a;
    public volatile x79 b;

    public d48(ut7 ut7Var, x79 x79Var) {
        this.a = ut7Var;
        this.b = x79Var;
    }

    public final void a(jg3 jg3Var) {
        x79 x79Var;
        x79 x79Var2;
        x79 x79Var3 = this.b;
        et2 et2Var = d;
        if (x79Var3 != et2Var) {
            jg3Var.g(x79Var3);
            return;
        }
        synchronized (this) {
            x79Var = this.b;
            if (x79Var != et2Var) {
                x79Var2 = x79Var;
            } else {
                this.a = new yo6(this.a, jg3Var, (byte) 14);
                x79Var2 = null;
            }
        }
        if (x79Var2 != null) {
            jg3Var.g(x79Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
