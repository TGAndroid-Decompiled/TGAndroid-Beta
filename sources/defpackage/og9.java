package defpackage;
public final class og9 extends it5 {
    public static final og9 n;
    public final transient kx7 e;
    public final transient int f;
    public transient ht5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new og9(obj);
    }

    public og9(kx7 kx7Var) {
        this.e = kx7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = kx7Var.c;
            if (i < i2) {
                u4f.j(i, i2);
                j += kx7Var.b[i];
                i++;
            } else {
                this.f = oye.d(j);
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
