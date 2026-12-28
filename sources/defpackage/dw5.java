package defpackage;
public final class dw5 extends dv5 {
    public final mv5 c;

    public dw5(mv5 mv5Var) {
        this.c = mv5Var;
    }

    @Override
    public final Object get(int i) {
        mv5 mv5Var = this.c;
        switch (mv5Var.d) {
            case 0:
                jz7 jz7Var = ((uh9) mv5Var.e).e;
                evh.j(i, jz7Var.c);
                return new iz7(jz7Var, i);
            default:
                jz7 jz7Var2 = ((uh9) mv5Var.e).e;
                evh.j(i, jz7Var2.c);
                return jz7Var2.a[i];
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
