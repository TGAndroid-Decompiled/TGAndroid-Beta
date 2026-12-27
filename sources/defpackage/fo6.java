package defpackage;
public final class fo6 implements Runnable {
    public final byte a;
    public final qo6 b;
    public final int c;

    public fo6(qo6 qo6Var, int i, byte b) {
        this.a = b;
        this.b = qo6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qo6 qo6Var = this.b;
        switch (b) {
            case 0:
                qo6Var.P = false;
                qo6Var.j(i);
                return;
            case 1:
                qo6Var.P = false;
                qo6Var.j(i);
                return;
            case 2:
                qo6Var.Z0(i, null, true, null);
                return;
            default:
                qo6Var.Z0(i, null, true, null);
                return;
        }
    }
}
