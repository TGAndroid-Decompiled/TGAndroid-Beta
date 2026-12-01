package defpackage;
public final class abb implements Runnable {
    public final byte a;
    public final cbb b;

    public abb(cbb cbbVar, byte b) {
        this.a = b;
        this.b = cbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cbb cbbVar = this.b;
        switch (b) {
            case 0:
                cbbVar.e();
                return;
            default:
                cbbVar.b();
                return;
        }
    }
}
