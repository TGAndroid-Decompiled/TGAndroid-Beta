package defpackage;

import java.util.concurrent.CountDownLatch;
public final class eh1 implements Runnable {
    public final byte a;
    public final hh1 b;

    public eh1(hh1 hh1Var, byte b) {
        this.a = b;
        this.b = hh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hh1 hh1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                hh1Var.a(countDownLatch, null);
                hh1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                gl.d3(new eh1(hh1Var, (byte) 3));
                return;
            case 1:
                hh1Var.H = false;
                hh1Var.d(true);
                return;
            case 2:
                hh1Var.H = false;
                hh1Var.d(true);
                return;
            default:
                hh1Var.H = false;
                hh1Var.d(true);
                return;
        }
    }
}
