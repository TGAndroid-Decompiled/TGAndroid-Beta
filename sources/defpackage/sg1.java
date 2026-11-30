package defpackage;

import java.util.concurrent.CountDownLatch;
public final class sg1 implements Runnable {
    public final byte a;
    public final vg1 b;

    public sg1(vg1 vg1Var, byte b) {
        this.a = b;
        this.b = vg1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vg1 vg1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                vg1Var.a(countDownLatch, null);
                vg1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                hl.d3(new sg1(vg1Var, (byte) 3));
                return;
            case 1:
                vg1Var.H = false;
                vg1Var.d(true);
                return;
            case 2:
                vg1Var.H = false;
                vg1Var.d(true);
                return;
            default:
                vg1Var.H = false;
                vg1Var.d(true);
                return;
        }
    }
}
