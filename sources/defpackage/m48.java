package defpackage;
public final class m48 implements f79 {
    public static final dn7 c = new dn7((byte) 13);
    public static final ss2 d = new ss2((byte) 6);
    public ch3 a;
    public volatile f79 b;

    public m48(dn7 dn7Var, f79 f79Var) {
        this.a = dn7Var;
        this.b = f79Var;
    }

    public final void a(ch3 ch3Var) {
        f79 f79Var;
        f79 f79Var2;
        f79 f79Var3 = this.b;
        ss2 ss2Var = d;
        if (f79Var3 != ss2Var) {
            ch3Var.g(f79Var3);
            return;
        }
        synchronized (this) {
            f79Var = this.b;
            if (f79Var != ss2Var) {
                f79Var2 = f79Var;
            } else {
                this.a = new ao6(this.a, ch3Var, (byte) 17);
                f79Var2 = null;
            }
        }
        if (f79Var2 != null) {
            ch3Var.g(f79Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
