package defpackage;
public final class ir5 extends kq5 {
    public final tq5 c;

    public ir5(tq5 tq5Var) {
        this.c = tq5Var;
    }

    @Override
    public final Object get(int i) {
        tq5 tq5Var = this.c;
        switch (tq5Var.d) {
            case 0:
                bt7 bt7Var = ((hc9) tq5Var.e).e;
                kze.j(i, bt7Var.c);
                return new at7(bt7Var, i);
            default:
                bt7 bt7Var2 = ((hc9) tq5Var.e).e;
                kze.j(i, bt7Var2.c);
                return bt7Var2.a[i];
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
