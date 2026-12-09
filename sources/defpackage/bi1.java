package defpackage;

import java.util.concurrent.CountDownLatch;
public final class bi1 implements Runnable {
    public final byte a;
    public final ei1 b;

    public bi1(ei1 ei1Var, byte b) {
        this.a = b;
        this.b = ei1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei1 ei1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                ei1Var.a(countDownLatch, null);
                ei1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                bm.f3(new bi1(ei1Var, (byte) 3));
                return;
            case 1:
                ei1Var.H = false;
                ei1Var.d(true);
                return;
            case 2:
                ei1Var.H = false;
                ei1Var.d(true);
                return;
            default:
                ei1Var.H = false;
                ei1Var.d(true);
                return;
        }
    }
}
