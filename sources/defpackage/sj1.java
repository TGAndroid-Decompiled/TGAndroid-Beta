package defpackage;

import java.util.concurrent.CountDownLatch;
public final class sj1 implements Runnable {
    public final byte a;
    public final vj1 b;

    public sj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vj1 vj1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                vj1Var.a(countDownLatch, null);
                vj1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                cn.g3(new sj1(vj1Var, (byte) 3));
                return;
            case 1:
                vj1Var.K = false;
                vj1Var.d(true);
                return;
            case 2:
                vj1Var.K = false;
                vj1Var.d(true);
                return;
            default:
                vj1Var.K = false;
                vj1Var.d(true);
                return;
        }
    }
}
