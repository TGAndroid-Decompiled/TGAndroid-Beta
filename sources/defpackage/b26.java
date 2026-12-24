package defpackage;
public final class b26 extends b16 {
    public final k16 c;

    public b26(k16 k16Var) {
        this.c = k16Var;
    }

    @Override
    public final Object get(int i) {
        k16 k16Var = this.c;
        switch (k16Var.d) {
            case 0:
                v68 v68Var = ((fr9) k16Var.e).e;
                alf.j(i, v68Var.c);
                return new u68(v68Var, i);
            default:
                v68 v68Var2 = ((fr9) k16Var.e).e;
                alf.j(i, v68Var2.c);
                return v68Var2.a[i];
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
