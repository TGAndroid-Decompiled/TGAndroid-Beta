package defpackage;
public final class bk0 implements Runnable {
    public final byte a;
    public final kk0 b;

    public bk0(kk0 kk0Var, byte b) {
        this.a = b;
        this.b = kk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kk0 kk0Var = this.b;
        switch (b) {
            case 0:
                vk0 vk0Var = kk0Var.m0;
                i7e i7eVar = vk0Var.c;
                i7e i7eVar2 = i7eVar;
                if (i7eVar == null) {
                    ?? obj = new Object();
                    vk0Var.c = obj;
                    i7eVar2 = obj;
                }
                i7eVar2.b();
                return;
            default:
                kk0Var.m0.u = false;
                return;
        }
    }
}
