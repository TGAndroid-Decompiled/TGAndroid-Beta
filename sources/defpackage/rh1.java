package defpackage;

import java.util.concurrent.CountDownLatch;
public final class rh1 implements Runnable {
    public final byte a;
    public final uh1 b;

    public rh1(uh1 uh1Var, byte b) {
        this.a = b;
        this.b = uh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uh1 uh1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                uh1Var.a(countDownLatch, null);
                uh1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                pl.e3(new rh1(uh1Var, (byte) 3));
                return;
            case 1:
                uh1Var.H = false;
                uh1Var.d(true);
                return;
            case 2:
                uh1Var.H = false;
                uh1Var.d(true);
                return;
            default:
                uh1Var.H = false;
                uh1Var.d(true);
                return;
        }
    }
}
