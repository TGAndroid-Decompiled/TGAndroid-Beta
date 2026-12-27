package defpackage;

import java.util.concurrent.CountDownLatch;
public final class oj1 implements Runnable {
    public final byte a;
    public final rj1 b;

    public oj1(rj1 rj1Var, byte b) {
        this.a = b;
        this.b = rj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rj1 rj1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                rj1Var.a(countDownLatch, null);
                rj1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                an.h3(new oj1(rj1Var, (byte) 3));
                return;
            case 1:
                rj1Var.K = false;
                rj1Var.d(true);
                return;
            case 2:
                rj1Var.K = false;
                rj1Var.d(true);
                return;
            default:
                rj1Var.K = false;
                rj1Var.d(true);
                return;
        }
    }
}
