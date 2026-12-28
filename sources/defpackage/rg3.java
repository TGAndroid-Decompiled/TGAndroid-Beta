package defpackage;

import java.util.concurrent.CountDownLatch;
public final class rg3 implements paf {
    public final byte a;
    public final Object b;

    public rg3(Object obj, byte b) {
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
                gxe gxeVar = ((pfe) obj).d;
                gxeVar.getClass();
                gxeVar.v();
                mb3.c();
                return;
            case 2:
                ((gxe) obj).C();
                return;
            default:
                ((vs2) obj).e();
                return;
        }
    }
}
