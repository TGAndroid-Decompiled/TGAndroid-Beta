package defpackage;
public final class ce9 extends fs5 {
    public static final ce9 n;
    public final transient iw7 e;
    public final transient int f;
    public transient es5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new ce9(obj);
    }

    public ce9(iw7 iw7Var) {
        this.e = iw7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = iw7Var.c;
            if (i < i2) {
                a7i.j(i, i2);
                j += iw7Var.b[i];
                i++;
            } else {
                this.f = h1i.e(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final hs5 o() {
        es5 es5Var = this.h;
        if (es5Var == null) {
            es5 es5Var2 = new es5(this, (byte) 1);
            this.h = es5Var2;
            return es5Var2;
        }
        return es5Var;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
