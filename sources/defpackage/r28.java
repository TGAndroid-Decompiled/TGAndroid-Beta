package defpackage;
public final class r28 implements d69 {
    public static final ss7 c = new ss7((byte) 9);
    public static final gt2 d = new gt2((byte) 6);
    public mg3 a;
    public volatile d69 b;

    public r28(ss7 ss7Var, d69 d69Var) {
        this.a = ss7Var;
        this.b = d69Var;
    }

    public final void a(mg3 mg3Var) {
        d69 d69Var;
        d69 d69Var2;
        d69 d69Var3 = this.b;
        gt2 gt2Var = d;
        if (d69Var3 != gt2Var) {
            mg3Var.d(d69Var3);
            return;
        }
        synchronized (this) {
            d69Var = this.b;
            if (d69Var != gt2Var) {
                d69Var2 = d69Var;
            } else {
                this.a = new jt6(this.a, mg3Var, (byte) 13);
                d69Var2 = null;
            }
        }
        if (d69Var2 != null) {
            mg3Var.d(d69Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
