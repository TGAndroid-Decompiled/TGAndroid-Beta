package defpackage;
public final class gt5 extends is5 {
    public final rs5 c;

    public gt5(rs5 rs5Var) {
        this.c = rs5Var;
    }

    @Override
    public final Object get(int i) {
        rs5 rs5Var = this.c;
        switch (rs5Var.d) {
            case 0:
                tv7 tv7Var = ((ye9) rs5Var.e).e;
                v2f.j(i, tv7Var.c);
                return new sv7(tv7Var, i);
            default:
                tv7 tv7Var2 = ((ye9) rs5Var.e).e;
                v2f.j(i, tv7Var2.c);
                return tv7Var2.a[i];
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
