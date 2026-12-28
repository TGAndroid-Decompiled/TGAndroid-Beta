package defpackage;
public final class v28 implements n59 {
    public static final yl7 c = new yl7((byte) 14);
    public static final rs2 d = new rs2((byte) 6);
    public bh3 a;
    public volatile n59 b;

    public v28(yl7 yl7Var, n59 n59Var) {
        this.a = yl7Var;
        this.b = n59Var;
    }

    public final void a(bh3 bh3Var) {
        n59 n59Var;
        n59 n59Var2;
        n59 n59Var3 = this.b;
        rs2 rs2Var = d;
        if (n59Var3 != rs2Var) {
            bh3Var.g(n59Var3);
            return;
        }
        synchronized (this) {
            n59Var = this.b;
            if (n59Var != rs2Var) {
                n59Var2 = n59Var;
            } else {
                this.a = new ln6(this.a, bh3Var, (byte) 16);
                n59Var2 = null;
            }
        }
        if (n59Var2 != null) {
            bh3Var.g(n59Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
