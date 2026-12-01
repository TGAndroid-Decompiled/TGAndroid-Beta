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
                ev7 ev7Var = ((je9) xr5Var.e).e;
                y1f.j(i, ev7Var.c);
                return new dv7(ev7Var, i);
            default:
                ev7 ev7Var2 = ((je9) xr5Var.e).e;
                y1f.j(i, ev7Var2.c);
                return ev7Var2.a[i];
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
