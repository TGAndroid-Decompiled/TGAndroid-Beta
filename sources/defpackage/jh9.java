package defpackage;
public final class jh9 extends lu5 {
    public static final jh9 n;
    public final transient cy7 e;
    public final transient int f;
    public transient ku5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new jh9(obj);
    }

    public jh9(cy7 cy7Var) {
        this.e = cy7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = cy7Var.c;
            if (i < i2) {
                g5f.j(i, i2);
                j += cy7Var.b[i];
                i++;
            } else {
                this.f = aze.d(j);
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
