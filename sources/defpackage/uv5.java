package defpackage;
public final class uv5 extends wu5 {
    public final fv5 c;

    public uv5(fv5 fv5Var) {
        this.c = fv5Var;
    }

    @Override
    public final Object get(int i) {
        fv5 fv5Var = this.c;
        switch (fv5Var.d) {
            case 0:
                zy7 zy7Var = ((li9) fv5Var.e).e;
                a7f.j(i, zy7Var.c);
                return new yy7(zy7Var, i);
            default:
                zy7 zy7Var2 = ((li9) fv5Var.e).e;
                a7f.j(i, zy7Var2.c);
                return zy7Var2.a[i];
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
