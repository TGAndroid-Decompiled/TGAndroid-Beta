package defpackage;

import java.util.concurrent.CountDownLatch;
public final class ci1 implements Runnable {
    public final byte a;
    public final fi1 b;

    public ci1(fi1 fi1Var, byte b) {
        this.a = b;
        this.b = fi1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fi1 fi1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                fi1Var.a(countDownLatch, null);
                fi1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                bm.f3(new ci1(fi1Var, (byte) 3));
                return;
            case 1:
                fi1Var.H = false;
                fi1Var.d(true);
                return;
            case 2:
                fi1Var.H = false;
                fi1Var.d(true);
                return;
            default:
                fi1Var.H = false;
                fi1Var.d(true);
                return;
        }
    }
}
