package defpackage;
public final class ms5 extends or5 {
    public final xr5 c;

    public ms5(xr5 xr5Var) {
        this.c = xr5Var;
    }

    @Override
    public final Object get(int i) {
        xr5 xr5Var = this.c;
        switch (xr5Var.d) {
            case 0:
                av7 av7Var = ((fe9) xr5Var.e).e;
                u1f.j(i, av7Var.c);
                return new zu7(av7Var, i);
            default:
                av7 av7Var2 = ((fe9) xr5Var.e).e;
                u1f.j(i, av7Var2.c);
                return av7Var2.a[i];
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
