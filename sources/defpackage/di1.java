package defpackage;

import java.util.concurrent.CountDownLatch;
public final class di1 implements Runnable {
    public final byte a;
    public final gi1 b;

    public di1(gi1 gi1Var, byte b) {
        this.a = b;
        this.b = gi1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gi1 gi1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                gi1Var.a(countDownLatch, null);
                gi1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                nm.h3(new di1(gi1Var, (byte) 3));
                return;
            case 1:
                gi1Var.K = false;
                gi1Var.d(true);
                return;
            case 2:
                gi1Var.K = false;
                gi1Var.d(true);
                return;
            default:
                gi1Var.K = false;
                gi1Var.d(true);
                return;
        }
    }
}
