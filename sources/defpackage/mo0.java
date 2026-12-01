package defpackage;

import java.util.concurrent.CountDownLatch;
public final class mo0 implements Runnable {
    public final byte a;
    public final wo0 b;

    public mo0(wo0 wo0Var, byte b) {
        this.a = b;
        this.b = wo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wo0 wo0Var = this.b;
        switch (b) {
            case 0:
                wo0Var.h0 = false;
                wo0Var.J0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                wo0Var.F0(countDownLatch, null);
                wo0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                or7.f(wo0Var.T).d(new mo0(wo0Var, (byte) 4));
                return;
            case 2:
                wo0Var.h0 = false;
                wo0Var.J0(true);
                return;
            case 3:
                wo0Var.h0 = false;
                wo0Var.J0(true);
                return;
            default:
                gl.d3(new mo0(wo0Var, (byte) 0));
                return;
        }
    }
}
