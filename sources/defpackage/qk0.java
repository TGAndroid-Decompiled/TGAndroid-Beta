package defpackage;
public final class qk0 implements Runnable {
    public final byte a;
    public final zk0 b;

    public qk0(zk0 zk0Var, byte b) {
        this.a = b;
        this.b = zk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zk0 zk0Var = this.b;
        switch (b) {
            case 0:
                kl0 kl0Var = zk0Var.p0;
                yrg yrgVar = kl0Var.c;
                yrg yrgVar2 = yrgVar;
                if (yrgVar == null) {
                    ?? obj = new Object();
                    kl0Var.c = obj;
                    yrgVar2 = obj;
                }
                yrgVar2.b();
                return;
            default:
                zk0Var.p0.u = false;
                return;
        }
    }
}
