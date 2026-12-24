package defpackage;
public final class pj7 implements Runnable {
    public final byte a;
    public final fk7 b;

    public pj7(fk7 fk7Var, byte b) {
        this.a = b;
        this.b = fk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fk7 fk7Var = this.b;
        switch (b) {
            case 0:
                fk7Var.l();
                return;
            case 1:
                fk7Var.getClass();
                x8b.f(false);
                x8b x8bVar = fk7Var.l0;
                if (x8bVar != null) {
                    x8bVar.b(fk7Var.I);
                }
                cn.g3(new pj7(fk7Var, (byte) 0));
                return;
            case 2:
                x8b.f(false);
                x8b x8bVar2 = fk7Var.l0;
                if (x8bVar2 != null) {
                    x8bVar2.b(fk7Var.I);
                }
                cn.g3(new pj7(fk7Var, (byte) 3));
                return;
            default:
                fk7Var.k();
                return;
        }
    }
}
