package defpackage;
public final class ty9 implements Runnable {
    public final byte a;
    public final iz9 b;
    public final fz9 c;

    public ty9(iz9 iz9Var, fz9 fz9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = iz9Var;
        this.c = fz9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e.c(this.c.a);
                return;
            case 1:
                this.b.e.c(this.c.a);
                return;
            default:
                iz9 iz9Var = this.b;
                fz9 fz9Var = this.c;
                cie cieVar = iz9Var.e;
                long j = fz9Var.a;
                synchronized (cieVar) {
                    cieVar.c(j);
                }
                return;
        }
    }

    public ty9(iz9 iz9Var, fz9 fz9Var, int i, byte b) {
        this.a = b;
        this.b = iz9Var;
        this.c = fz9Var;
    }
}
