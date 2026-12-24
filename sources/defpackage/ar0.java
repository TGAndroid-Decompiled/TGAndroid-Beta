package defpackage;

import java.util.concurrent.CountDownLatch;
public final class ar0 implements Runnable {
    public final byte a;
    public final kr0 b;

    public ar0(kr0 kr0Var, byte b) {
        this.a = b;
        this.b = kr0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kr0 kr0Var = this.b;
        switch (b) {
            case 0:
                kr0Var.k0 = false;
                kr0Var.R0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                kr0Var.N0(countDownLatch, null);
                kr0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                j38.f(kr0Var.W).d(new ar0(kr0Var, (byte) 4));
                return;
            case 2:
                kr0Var.k0 = false;
                kr0Var.R0(true);
                return;
            case 3:
                kr0Var.k0 = false;
                kr0Var.R0(true);
                return;
            default:
                cn.g3(new ar0(kr0Var, (byte) 0));
                return;
        }
    }
}
