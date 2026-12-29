package defpackage;

import java.util.concurrent.CountDownLatch;
public final class ei1 implements Runnable {
    public final byte a;
    public final hi1 b;

    public ei1(hi1 hi1Var, byte b) {
        this.a = b;
        this.b = hi1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hi1 hi1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                hi1Var.a(countDownLatch, null);
                hi1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                nm.h3(new ei1(hi1Var, (byte) 3));
                return;
            case 1:
                hi1Var.K = false;
                hi1Var.d(true);
                return;
            case 2:
                hi1Var.K = false;
                hi1Var.d(true);
                return;
            default:
                hi1Var.K = false;
                hi1Var.d(true);
                return;
        }
    }
}
