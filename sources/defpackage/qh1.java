package defpackage;

import java.util.concurrent.CountDownLatch;
public final class qh1 implements Runnable {
    public final byte a;
    public final th1 b;

    public qh1(th1 th1Var, byte b) {
        this.a = b;
        this.b = th1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        th1 th1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                th1Var.a(countDownLatch, null);
                th1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                hm.c3(new qh1(th1Var, (byte) 3));
                return;
            case 1:
                th1Var.H = false;
                th1Var.d(true);
                return;
            case 2:
                th1Var.H = false;
                th1Var.d(true);
                return;
            default:
                th1Var.H = false;
                th1Var.d(true);
                return;
        }
    }
}
