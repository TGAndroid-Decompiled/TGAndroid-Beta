package defpackage;
public final class ed9 extends cr5 {
    public static final ed9 n;
    public final transient zt7 e;
    public final transient int f;
    public transient br5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new ed9(obj);
    }

    public ed9(zt7 zt7Var) {
        this.e = zt7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = zt7Var.c;
            if (i < i2) {
                u0f.j(i, i2);
                j += zt7Var.b[i];
                i++;
            } else {
                this.f = que.d(j);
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
