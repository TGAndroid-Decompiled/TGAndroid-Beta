package defpackage;
public final class mj9 extends pv5 {
    public static final mj9 n;
    public final transient p08 e;
    public final transient int f;
    public transient ov5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new mj9(obj);
    }

    public mj9(p08 p08Var) {
        this.e = p08Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = p08Var.c;
            if (i < i2) {
                wyh.j(i, i2);
                j += p08Var.b[i];
                i++;
            } else {
                this.f = xsh.e(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final rv5 o() {
        ov5 ov5Var = this.h;
        if (ov5Var == null) {
            ov5 ov5Var2 = new ov5(this, (byte) 1);
            this.h = ov5Var2;
            return ov5Var2;
        }
        return ov5Var;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
