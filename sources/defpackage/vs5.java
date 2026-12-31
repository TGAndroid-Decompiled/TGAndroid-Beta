package defpackage;
public final class vs5 extends vr5 {
    public final es5 c;

    public vs5(es5 es5Var) {
        this.c = es5Var;
    }

    @Override
    public final Object get(int i) {
        es5 es5Var = this.c;
        switch (es5Var.d) {
            case 0:
                iw7 iw7Var = ((ce9) es5Var.e).e;
                a7i.j(i, iw7Var.c);
                return new hw7(iw7Var, i);
            default:
                iw7 iw7Var2 = ((ce9) es5Var.e).e;
                a7i.j(i, iw7Var2.c);
                return iw7Var2.a[i];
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
