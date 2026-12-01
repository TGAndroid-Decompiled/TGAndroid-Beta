package defpackage;
public final class bbb implements Runnable {
    public final byte a;
    public final dbb b;

    public bbb(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                dbbVar.e();
                return;
            default:
                dbbVar.b();
                return;
        }
    }
}
