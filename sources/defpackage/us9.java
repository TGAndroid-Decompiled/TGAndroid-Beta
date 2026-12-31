package defpackage;
public final class us9 implements Runnable {
    public final byte a;
    public final kt9 b;
    public final ht9 c;

    public us9(kt9 kt9Var, ht9 ht9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = kt9Var;
        this.c = ht9Var;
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
                kt9 kt9Var = this.b;
                ht9 ht9Var = this.c;
                ere ereVar = kt9Var.e;
                long j = ht9Var.a;
                synchronized (ereVar) {
                    ereVar.c(j);
                }
                return;
        }
    }

    public us9(kt9 kt9Var, ht9 ht9Var, int i, byte b) {
        this.a = b;
        this.b = kt9Var;
        this.c = ht9Var;
    }
}
