package defpackage;

import java.util.concurrent.CountDownLatch;
public final class vj3 implements z0d {
    public final byte a;
    public final Object b;

    public vj3(Object obj, byte b) {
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
                dy6 dy6Var = ((y4c) obj).d;
                dy6Var.getClass();
                dy6Var.x();
                re3.c();
                return;
            case 2:
                ((dy6) obj).J();
                return;
            default:
                ((sv2) obj).e();
                return;
        }
    }
}
