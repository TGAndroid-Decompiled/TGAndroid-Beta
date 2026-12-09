package defpackage;

import java.util.concurrent.CountDownLatch;
public final class jp0 implements Runnable {
    public final byte a;
    public final tp0 b;

    public jp0(tp0 tp0Var, byte b) {
        this.a = b;
        this.b = tp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tp0 tp0Var = this.b;
        switch (b) {
            case 0:
                tp0Var.h0 = false;
                tp0Var.J0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                tp0Var.F0(countDownLatch, null);
                tp0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                dv7.f(tp0Var.T).d(new jp0(tp0Var, (byte) 4));
                return;
            case 2:
                tp0Var.h0 = false;
                tp0Var.J0(true);
                return;
            case 3:
                tp0Var.h0 = false;
                tp0Var.J0(true);
                return;
            default:
                bm.f3(new jp0(tp0Var, (byte) 0));
                return;
        }
    }
}
