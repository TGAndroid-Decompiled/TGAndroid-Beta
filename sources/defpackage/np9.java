package defpackage;
public final class np9 extends e06 {
    public static final np9 n;
    public final transient g58 e;
    public final transient int f;
    public transient d06 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new np9(obj);
    }

    public np9(g58 g58Var) {
        this.e = g58Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = g58Var.c;
            if (i < i2) {
                nif.j(i, i2);
                j += g58Var.b[i];
                i++;
            } else {
                this.f = bcf.e(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final g06 o() {
        d06 d06Var = this.h;
        if (d06Var == null) {
            d06 d06Var2 = new d06(this, (byte) 1);
            this.h = d06Var2;
            return d06Var2;
        }
        return d06Var;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
