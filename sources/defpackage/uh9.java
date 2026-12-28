package defpackage;
public final class uh9 extends nv5 {
    public static final uh9 n;
    public final transient jz7 e;
    public final transient int f;
    public transient mv5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new uh9(obj);
    }

    public uh9(jz7 jz7Var) {
        this.e = jz7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = jz7Var.c;
            if (i < i2) {
                evh.j(i, i2);
                j += jz7Var.b[i];
                i++;
            } else {
                this.f = eph.e(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final pv5 o() {
        mv5 mv5Var = this.h;
        if (mv5Var == null) {
            mv5 mv5Var2 = new mv5(this, (byte) 1);
            this.h = mv5Var2;
            return mv5Var2;
        }
        return mv5Var;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
