package defpackage;

import java.util.concurrent.CountDownLatch;
public final class ri3 implements oyc {
    public final byte a;
    public final Object b;

    public ri3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                return;
            case 1:
                sw6 sw6Var = ((x2c) obj).d;
                sw6Var.getClass();
                sw6Var.x();
                nd3.c();
                return;
            case 2:
                ((sw6) obj).G();
                return;
            default:
                ((pu2) obj).e();
                return;
        }
    }
}
