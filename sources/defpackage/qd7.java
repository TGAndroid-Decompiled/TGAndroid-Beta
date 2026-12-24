package defpackage;
public final class qd7 implements Runnable {
    public final byte a;
    public final fe7 b;

    public qd7(fe7 fe7Var, byte b) {
        this.a = b;
        this.b = fe7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fe7 fe7Var = this.b;
        switch (b) {
            case 0:
                fe7Var.l();
                return;
            case 1:
                fe7Var.getClass();
                c1b.f(false);
                c1b c1bVar = fe7Var.i0;
                if (c1bVar != null) {
                    c1bVar.b(fe7Var.F);
                }
                bm.g3(new qd7(fe7Var, (byte) 0));
                return;
            case 2:
                c1b.f(false);
                c1b c1bVar2 = fe7Var.i0;
                if (c1bVar2 != null) {
                    c1bVar2.b(fe7Var.F);
                }
                bm.g3(new qd7(fe7Var, (byte) 3));
                return;
            default:
                fe7Var.k();
                return;
        }
    }
}
