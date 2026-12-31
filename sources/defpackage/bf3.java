package defpackage;

import java.util.concurrent.CountDownLatch;
public final class bf3 implements omf {
    public final byte a;
    public final Object b;

    public bf3(Object obj, byte b) {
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
                mo6 mo6Var = ((nre) obj).d;
                mo6Var.getClass();
                mo6Var.B();
                y93.c();
                return;
            case 2:
                ((mo6) obj).C();
                return;
            default:
                ((gr2) obj).e();
                return;
        }
    }
}
