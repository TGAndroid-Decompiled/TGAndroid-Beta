package defpackage;
public final class av5 extends cu5 {
    public final lu5 c;

    public av5(lu5 lu5Var) {
        this.c = lu5Var;
    }

    @Override
    public final Object get(int i) {
        lu5 lu5Var = this.c;
        switch (lu5Var.d) {
            case 0:
                py7 py7Var = ((sh9) lu5Var.e).e;
                p5f.j(i, py7Var.c);
                return new oy7(py7Var, i);
            default:
                py7 py7Var2 = ((sh9) lu5Var.e).e;
                p5f.j(i, py7Var2.c);
                return py7Var2.a[i];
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
