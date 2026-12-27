package defpackage;
public final class t16 extends t06 {
    public final c16 c;

    public t16(c16 c16Var) {
        this.c = c16Var;
    }

    @Override
    public final Object get(int i) {
        c16 c16Var = this.c;
        switch (c16Var.d) {
            case 0:
                q68 q68Var = ((zq9) c16Var.e).e;
                i4h.j(i, q68Var.c);
                return new p68(q68Var, i);
            default:
                q68 q68Var2 = ((zq9) c16Var.e).e;
                i4h.j(i, q68Var2.c);
                return q68Var2.a[i];
        }
    }

    @Override
    public final boolean m() {
        return this.c.m();
    }

    @Override
    public final int size() {
        return this.c.size();
    }
}
