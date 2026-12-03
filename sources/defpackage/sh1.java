package defpackage;

import java.util.concurrent.CountDownLatch;
public final class sh1 implements Runnable {
    public final byte a;
    public final vh1 b;

    public sh1(vh1 vh1Var, byte b) {
        this.a = b;
        this.b = vh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vh1 vh1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                vh1Var.a(countDownLatch, null);
                vh1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                pl.e3(new sh1(vh1Var, (byte) 3));
                return;
            case 1:
                vh1Var.H = false;
                vh1Var.d(true);
                return;
            case 2:
                vh1Var.H = false;
                vh1Var.d(true);
                return;
            default:
                vh1Var.H = false;
                vh1Var.d(true);
                return;
        }
    }
}
