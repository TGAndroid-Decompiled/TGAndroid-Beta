package defpackage;

import java.util.concurrent.CountDownLatch;
public final class sg3 implements lef {
    public final byte a;
    public final Object b;

    public sg3(Object obj, byte b) {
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
                fs6 fs6Var = ((lie) obj).d;
                fs6Var.getClass();
                fs6Var.y();
                nb3.c();
                return;
            case 2:
                ((fs6) obj).C();
                return;
            default:
                ((ws2) obj).e();
                return;
        }
    }
}
