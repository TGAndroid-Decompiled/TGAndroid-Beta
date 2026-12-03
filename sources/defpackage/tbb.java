package defpackage;
public final class tbb implements Runnable {
    public final byte a;
    public final vbb b;

    public tbb(vbb vbbVar, byte b) {
        this.a = b;
        this.b = vbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vbb vbbVar = this.b;
        switch (b) {
            case 0:
                vbbVar.e();
                return;
            default:
                vbbVar.b();
                return;
        }
    }
}
