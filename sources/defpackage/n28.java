package defpackage;
public final class n28 implements a69 {
    public static final ps7 c = new ps7((byte) 9);
    public static final gt2 d = new gt2((byte) 6);
    public mg3 a;
    public volatile a69 b;

    public n28(ps7 ps7Var, a69 a69Var) {
        this.a = ps7Var;
        this.b = a69Var;
    }

    public final void a(mg3 mg3Var) {
        a69 a69Var;
        a69 a69Var2;
        a69 a69Var3 = this.b;
        gt2 gt2Var = d;
        if (a69Var3 != gt2Var) {
            mg3Var.d(a69Var3);
            return;
        }
        synchronized (this) {
            a69Var = this.b;
            if (a69Var != gt2Var) {
                a69Var2 = a69Var;
            } else {
                this.a = new gt6(this.a, mg3Var, (byte) 13);
                a69Var2 = null;
            }
        }
        if (a69Var2 != null) {
            mg3Var.d(a69Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
