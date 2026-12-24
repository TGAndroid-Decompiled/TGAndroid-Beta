package defpackage;

import java.util.concurrent.CountDownLatch;
public final class ip0 implements Runnable {
    public final byte a;
    public final sp0 b;

    public ip0(sp0 sp0Var, byte b) {
        this.a = b;
        this.b = sp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                sp0Var.h0 = false;
                sp0Var.K0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                sp0Var.G0(countDownLatch, null);
                sp0Var.H0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                xw7.f(sp0Var.T).d(new ip0(sp0Var, (byte) 4));
                return;
            case 2:
                sp0Var.h0 = false;
                sp0Var.K0(true);
                return;
            case 3:
                sp0Var.h0 = false;
                sp0Var.K0(true);
                return;
            default:
                bm.g3(new ip0(sp0Var, (byte) 0));
                return;
        }
    }
}
