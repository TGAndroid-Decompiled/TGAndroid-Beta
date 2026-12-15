package defpackage;
public final class qx9 implements Runnable {
    public final byte a;
    public final gy9 b;
    public final cy9 c;

    public qx9(gy9 gy9Var, cy9 cy9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = gy9Var;
        this.c = cy9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gy9 gy9Var = this.b;
                cy9 cy9Var = this.c;
                ((nub) gy9Var.e).c(cy9Var.a);
                return;
            case 1:
                gy9 gy9Var2 = this.b;
                cy9 cy9Var2 = this.c;
                ((nub) gy9Var2.e).c(cy9Var2.a);
                return;
            default:
                gy9 gy9Var3 = this.b;
                cy9 cy9Var3 = this.c;
                dy9 dy9Var = gy9Var3.e;
                long j = cy9Var3.a;
                nub nubVar = (nub) dy9Var;
                synchronized (nubVar) {
                    nubVar.c(j);
                }
                return;
        }
    }

    public qx9(gy9 gy9Var, cy9 cy9Var, int i, byte b) {
        this.a = b;
        this.b = gy9Var;
        this.c = cy9Var;
    }
}
