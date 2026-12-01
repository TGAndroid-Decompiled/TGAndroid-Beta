package defpackage;
public final class ie9 extends zr5 {
    public static final ie9 n;
    public final transient dv7 e;
    public final transient int f;
    public transient yr5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new ie9(obj);
    }

    public ie9(dv7 dv7Var) {
        this.e = dv7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = dv7Var.c;
            if (i < i2) {
                x1f.j(i, i2);
                j += dv7Var.b[i];
                i++;
            } else {
                this.f = vve.d(j);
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
