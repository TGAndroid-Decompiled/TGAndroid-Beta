package defpackage;
public final class nt9 implements Runnable {
    public final byte a;
    public final du9 b;
    public final zt9 c;

    public nt9(du9 du9Var, zt9 zt9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = du9Var;
        this.c = zt9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                du9 du9Var = this.b;
                zt9 zt9Var = this.c;
                ((mpb) du9Var.e).c(zt9Var.a);
                return;
            case 1:
                du9 du9Var2 = this.b;
                zt9 zt9Var2 = this.c;
                ((mpb) du9Var2.e).c(zt9Var2.a);
                return;
            default:
                du9 du9Var3 = this.b;
                zt9 zt9Var3 = this.c;
                au9 au9Var = du9Var3.e;
                long j = zt9Var3.a;
                mpb mpbVar = (mpb) au9Var;
                synchronized (mpbVar) {
                    mpbVar.c(j);
                }
                return;
        }
    }

    public nt9(du9 du9Var, zt9 zt9Var, int i, byte b) {
        this.a = b;
        this.b = du9Var;
        this.c = zt9Var;
    }
}
