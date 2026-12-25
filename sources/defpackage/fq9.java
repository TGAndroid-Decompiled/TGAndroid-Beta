package defpackage;
public final class fq9 extends h16 {
    public static final fq9 n;
    public final transient h68 e;
    public final transient int f;
    public transient g16 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new fq9(obj);
    }

    public fq9(h68 h68Var) {
        this.e = h68Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = h68Var.c;
            if (i < i2) {
                tjf.j(i, i2);
                j += h68Var.b[i];
                i++;
            } else {
                this.f = hdf.e(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final j16 o() {
        g16 g16Var = this.h;
        if (g16Var == null) {
            g16 g16Var2 = new g16(this, (byte) 1);
            this.h = g16Var2;
            return g16Var2;
        }
        return g16Var;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
