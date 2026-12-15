package defpackage;
public final class o28 implements b69 {
    public static final qs7 c = new qs7((byte) 9);
    public static final gt2 d = new gt2((byte) 6);
    public mg3 a;
    public volatile b69 b;

    public o28(qs7 qs7Var, b69 b69Var) {
        this.a = qs7Var;
        this.b = b69Var;
    }

    public final void a(mg3 mg3Var) {
        b69 b69Var;
        b69 b69Var2;
        b69 b69Var3 = this.b;
        gt2 gt2Var = d;
        if (b69Var3 != gt2Var) {
            mg3Var.d(b69Var3);
            return;
        }
        synchronized (this) {
            b69Var = this.b;
            if (b69Var != gt2Var) {
                b69Var2 = b69Var;
            } else {
                this.a = new ht6(this.a, mg3Var, (byte) 13);
                b69Var2 = null;
            }
        }
        if (b69Var2 != null) {
            mg3Var.d(b69Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
