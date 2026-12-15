package defpackage;
public final class li9 extends gv5 {
    public static final li9 n;
    public final transient zy7 e;
    public final transient int f;
    public transient fv5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new li9(obj);
    }

    public li9(zy7 zy7Var) {
        this.e = zy7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = zy7Var.c;
            if (i < i2) {
                a7f.j(i, i2);
                j += zy7Var.b[i];
                i++;
            } else {
                this.f = v0f.d(j);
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
