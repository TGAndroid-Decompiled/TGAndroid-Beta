package defpackage;
public final class qj0 implements Runnable {
    public final byte a;
    public final zj0 b;

    public qj0(zj0 zj0Var, byte b) {
        this.a = b;
        this.b = zj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zj0 zj0Var = this.b;
        switch (b) {
            case 0:
                kk0 kk0Var = zj0Var.m0;
                vzd vzdVar = kk0Var.c;
                vzd vzdVar2 = vzdVar;
                if (vzdVar == null) {
                    ?? obj = new Object();
                    kk0Var.c = obj;
                    vzdVar2 = obj;
                }
                vzdVar2.b();
                return;
            default:
                zj0Var.m0.u = false;
                return;
        }
    }
}
