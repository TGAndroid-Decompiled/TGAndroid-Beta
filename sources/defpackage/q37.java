package defpackage;
public final class q37 implements Runnable {
    public final byte a;
    public final w37 b;
    public final fo8 c;

    public q37(w37 w37Var, fo8 fo8Var, byte b) {
        this.a = b;
        this.b = w37Var;
        this.c = fo8Var;
    }

    @Override
    public final void run() {
        j0c j0cVar;
        byte b = this.a;
        fo8 fo8Var = this.c;
        w37 w37Var = this.b;
        switch (b) {
            case 0:
                w37Var.p.S(w37Var.f0(fo8Var));
                i80 i80Var = w37Var.l;
                if (fo8Var.q().a(17)) {
                    j0cVar = fo8Var.y0();
                } else {
                    j0cVar = j0c.a;
                }
                i80Var.w(j0cVar);
                return;
            default:
                w37Var.p.S(w37Var.f0(fo8Var));
                return;
        }
    }
}
