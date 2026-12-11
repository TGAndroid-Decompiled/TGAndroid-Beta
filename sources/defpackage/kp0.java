package defpackage;

import java.util.concurrent.CountDownLatch;
public final class kp0 implements Runnable {
    public final byte a;
    public final up0 b;

    public kp0(up0 up0Var, byte b) {
        this.a = b;
        this.b = up0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        up0 up0Var = this.b;
        switch (b) {
            case 0:
                up0Var.h0 = false;
                up0Var.K0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                up0Var.G0(countDownLatch, null);
                up0Var.H0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                ru7.f(up0Var.T).d(new kp0(up0Var, (byte) 4));
                return;
            case 2:
                up0Var.h0 = false;
                up0Var.K0(true);
                return;
            case 3:
                up0Var.h0 = false;
                up0Var.K0(true);
                return;
            default:
                am.f3(new kp0(up0Var, (byte) 0));
                return;
        }
    }
}
