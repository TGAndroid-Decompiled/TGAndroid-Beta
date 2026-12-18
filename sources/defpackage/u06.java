package defpackage;
public final class u06 extends uz5 {
    public final d06 c;

    public u06(d06 d06Var) {
        this.c = d06Var;
    }

    @Override
    public final Object get(int i) {
        d06 d06Var = this.c;
        switch (d06Var.d) {
            case 0:
                g58 g58Var = ((np9) d06Var.e).e;
                nif.j(i, g58Var.c);
                return new f58(g58Var, i);
            default:
                g58 g58Var2 = ((np9) d06Var.e).e;
                nif.j(i, g58Var2.c);
                return g58Var2.a[i];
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
