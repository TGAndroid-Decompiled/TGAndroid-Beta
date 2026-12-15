package defpackage;
public final class pi9 extends jv5 {
    public static final pi9 n;
    public final transient dz7 e;
    public final transient int f;
    public transient iv5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new pi9(obj);
    }

    public pi9(dz7 dz7Var) {
        this.e = dz7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = dz7Var.c;
            if (i < i2) {
                m7f.j(i, i2);
                j += dz7Var.b[i];
                i++;
            } else {
                this.f = h1f.d(j);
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
