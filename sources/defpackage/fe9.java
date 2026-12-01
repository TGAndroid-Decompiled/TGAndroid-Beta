package defpackage;
public final class fe9 extends yr5 {
    public static final fe9 n;
    public final transient av7 e;
    public final transient int f;
    public transient xr5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new fe9(obj);
    }

    public fe9(av7 av7Var) {
        this.e = av7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = av7Var.c;
            if (i < i2) {
                u1f.j(i, i2);
                j += av7Var.b[i];
                i++;
            } else {
                this.f = sve.d(j);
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
