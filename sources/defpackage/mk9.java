package defpackage;
public final class mk9 extends vv5 {
    public static final mk9 n;
    public final transient j08 e;
    public final transient int f;
    public transient uv5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new mk9(obj);
    }

    public mk9(j08 j08Var) {
        this.e = j08Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = j08Var.c;
            if (i < i2) {
                vaf.j(i, i2);
                j += j08Var.b[i];
                i++;
            } else {
                this.f = p4f.d(j);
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
