package defpackage;

import java.util.concurrent.CountDownLatch;
public final class aq0 implements Runnable {
    public final byte a;
    public final kq0 b;

    public aq0(kq0 kq0Var, byte b) {
        this.a = b;
        this.b = kq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq0 kq0Var = this.b;
        switch (b) {
            case 0:
                kq0Var.k0 = false;
                kq0Var.R0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                kq0Var.N0(countDownLatch, null);
                kq0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                v18.f(kq0Var.W).d(new aq0(kq0Var, (byte) 4));
                return;
            case 2:
                kq0Var.k0 = false;
                kq0Var.R0(true);
                return;
            case 3:
                kq0Var.k0 = false;
                kq0Var.R0(true);
                return;
            default:
                cm.f3(new aq0(kq0Var, (byte) 0));
                return;
        }
    }
}
