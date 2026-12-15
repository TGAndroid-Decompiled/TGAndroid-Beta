package defpackage;
public final class mx9 implements Runnable {
    public final byte a;
    public final cy9 b;
    public final yx9 c;

    public mx9(cy9 cy9Var, yx9 yx9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = cy9Var;
        this.c = yx9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cy9 cy9Var = this.b;
                yx9 yx9Var = this.c;
                ((eub) cy9Var.e).c(yx9Var.a);
                return;
            case 1:
                cy9 cy9Var2 = this.b;
                yx9 yx9Var2 = this.c;
                ((eub) cy9Var2.e).c(yx9Var2.a);
                return;
            default:
                cy9 cy9Var3 = this.b;
                yx9 yx9Var3 = this.c;
                zx9 zx9Var = cy9Var3.e;
                long j = yx9Var3.a;
                eub eubVar = (eub) zx9Var;
                synchronized (eubVar) {
                    eubVar.c(j);
                }
                return;
        }
    }

    public mx9(cy9 cy9Var, yx9 yx9Var, int i, byte b) {
        this.a = b;
        this.b = cy9Var;
        this.c = yx9Var;
    }
}
