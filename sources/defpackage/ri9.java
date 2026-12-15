package defpackage;
public final class ri9 extends lv5 {
    public static final ri9 n;
    public final transient fz7 e;
    public final transient int f;
    public transient kv5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new ri9(obj);
    }

    public ri9(fz7 fz7Var) {
        this.e = fz7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = fz7Var.c;
            if (i < i2) {
                o7f.j(i, i2);
                j += fz7Var.b[i];
                i++;
            } else {
                this.f = j1f.d(j);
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
