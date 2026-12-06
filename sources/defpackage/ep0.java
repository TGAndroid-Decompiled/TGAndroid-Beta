package defpackage;

import java.util.concurrent.CountDownLatch;
public final class ep0 implements Runnable {
    public final byte a;
    public final op0 b;

    public ep0(op0 op0Var, byte b) {
        this.a = b;
        this.b = op0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        op0 op0Var = this.b;
        switch (b) {
            case 0:
                op0Var.h0 = false;
                op0Var.J0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                op0Var.F0(countDownLatch, null);
                op0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                yt7.f(op0Var.T).d(new ep0(op0Var, (byte) 4));
                return;
            case 2:
                op0Var.h0 = false;
                op0Var.J0(true);
                return;
            case 3:
                op0Var.h0 = false;
                op0Var.J0(true);
                return;
            default:
                ul.e3(new ep0(op0Var, (byte) 0));
                return;
        }
    }
}
