package defpackage;
public final class pt5 extends rs5 {
    public final at5 c;

    public pt5(at5 at5Var) {
        this.c = at5Var;
    }

    @Override
    public final Object get(int i) {
        at5 at5Var = this.c;
        switch (at5Var.d) {
            case 0:
                dx7 dx7Var = ((eg9) at5Var.e).e;
                q4f.j(i, dx7Var.c);
                return new cx7(dx7Var, i);
            default:
                dx7 dx7Var2 = ((eg9) at5Var.e).e;
                q4f.j(i, dx7Var2.c);
                return dx7Var2.a[i];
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
