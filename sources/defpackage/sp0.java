package defpackage;

import java.util.concurrent.CountDownLatch;
public final class sp0 implements Runnable {
    public final byte a;
    public final zp0 b;

    public sp0(zp0 zp0Var, byte b) {
        this.a = b;
        this.b = zp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zp0 zp0Var = this.b;
        switch (b) {
            case 0:
                zp0Var.k0 = false;
                zp0Var.R0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                zp0Var.N0(countDownLatch, null);
                zp0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                ws7.f(zp0Var.W).d(new sp0(zp0Var, (byte) 4));
                return;
            case 2:
                zp0Var.k0 = false;
                zp0Var.R0(true);
                return;
            case 3:
                zp0Var.k0 = false;
                zp0Var.R0(true);
                return;
            default:
                pm.h3(new sp0(zp0Var, (byte) 0));
                return;
        }
    }
}
