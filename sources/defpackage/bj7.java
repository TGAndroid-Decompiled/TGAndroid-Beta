package defpackage;
public final class bj7 implements Runnable {
    public final byte a;
    public final qj7 b;

    public bj7(qj7 qj7Var, byte b) {
        this.a = b;
        this.b = qj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qj7 qj7Var = this.b;
        switch (b) {
            case 0:
                qj7Var.l();
                return;
            case 1:
                qj7Var.getClass();
                y7b.f(false);
                y7b y7bVar = qj7Var.l0;
                if (y7bVar != null) {
                    y7bVar.b(qj7Var.I);
                }
                cn.g3(new bj7(qj7Var, (byte) 0));
                return;
            case 2:
                y7b.f(false);
                y7b y7bVar2 = qj7Var.l0;
                if (y7bVar2 != null) {
                    y7bVar2.b(qj7Var.I);
                }
                cn.g3(new bj7(qj7Var, (byte) 3));
                return;
            default:
                qj7Var.k();
                return;
        }
    }
}
