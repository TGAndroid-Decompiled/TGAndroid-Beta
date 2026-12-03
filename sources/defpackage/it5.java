package defpackage;
public final class it5 extends ks5 {
    public final ts5 c;

    public it5(ts5 ts5Var) {
        this.c = ts5Var;
    }

    @Override
    public final Object get(int i) {
        ts5 ts5Var = this.c;
        switch (ts5Var.d) {
            case 0:
                uv7 uv7Var = ((ze9) ts5Var.e).e;
                v2f.j(i, uv7Var.c);
                return new tv7(uv7Var, i);
            default:
                uv7 uv7Var2 = ((ze9) ts5Var.e).e;
                v2f.j(i, uv7Var2.c);
                return uv7Var2.a[i];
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
