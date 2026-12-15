package defpackage;
public final class oi9 extends iv5 {
    public static final oi9 n;
    public final transient cz7 e;
    public final transient int f;
    public transient hv5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new oi9(obj);
    }

    public oi9(cz7 cz7Var) {
        this.e = cz7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = cz7Var.c;
            if (i < i2) {
                k7f.j(i, i2);
                j += cz7Var.b[i];
                i++;
            } else {
                this.f = f1f.d(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
