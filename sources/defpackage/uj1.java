package defpackage;

import java.util.concurrent.CountDownLatch;
public final class uj1 implements Runnable {
    public final byte a;
    public final xj1 b;

    public uj1(xj1 xj1Var, byte b) {
        this.a = b;
        this.b = xj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xj1 xj1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                xj1Var.a(countDownLatch, null);
                xj1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                cn.g3(new uj1(xj1Var, (byte) 3));
                return;
            case 1:
                xj1Var.K = false;
                xj1Var.d(true);
                return;
            case 2:
                xj1Var.K = false;
                xj1Var.d(true);
                return;
            default:
                xj1Var.K = false;
                xj1Var.d(true);
                return;
        }
    }
}
