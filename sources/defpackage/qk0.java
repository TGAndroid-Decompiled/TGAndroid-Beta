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
                nvg nvgVar = kl0Var.c;
                nvg nvgVar2 = nvgVar;
                if (nvgVar == null) {
                    ?? obj = new Object();
                    kl0Var.c = obj;
                    nvgVar2 = obj;
                }
                nvgVar2.b();
                return;
            default:
                zk0Var.p0.u = false;
                return;
        }
    }
}
