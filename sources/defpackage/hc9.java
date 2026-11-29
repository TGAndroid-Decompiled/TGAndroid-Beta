package defpackage;
public final class hc9 extends uq5 {
    public static final hc9 n;
    public final transient bt7 e;
    public final transient int f;
    public transient tq5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new hc9(obj);
    }

    public hc9(bt7 bt7Var) {
        this.e = bt7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = bt7Var.c;
            if (i < i2) {
                kze.j(i, i2);
                j += bt7Var.b[i];
                i++;
            } else {
                this.f = ite.d(j);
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
