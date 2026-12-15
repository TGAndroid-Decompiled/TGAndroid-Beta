package defpackage;
public final class cp4 implements Runnable {
    public final byte a;
    public final byb b;

    public cp4(byb bybVar, byte b) {
        this.a = b;
        this.b = bybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byb bybVar = this.b;
        switch (b) {
            case 0:
                rv7.e().k(276, bybVar, Boolean.TRUE, null, -1);
                return;
            default:
                bybVar.r();
                return;
        }
    }
}
