package defpackage;
public final class sh9 extends mu5 {
    public static final sh9 n;
    public final transient py7 e;
    public final transient int f;
    public transient lu5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new sh9(obj);
    }

    public sh9(py7 py7Var) {
        this.e = py7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = py7Var.c;
            if (i < i2) {
                p5f.j(i, i2);
                j += py7Var.b[i];
                i++;
            } else {
                this.f = jze.d(j);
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
