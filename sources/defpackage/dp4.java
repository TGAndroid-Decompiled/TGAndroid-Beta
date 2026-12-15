package defpackage;
public final class dp4 implements Runnable {
    public final byte a;
    public final dyb b;

    public dp4(dyb dybVar, byte b) {
        this.a = b;
        this.b = dybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dyb dybVar = this.b;
        switch (b) {
            case 0:
                sv7.e().k(276, dybVar, Boolean.TRUE, null, -1);
                return;
            default:
                dybVar.r();
                return;
        }
    }
}
