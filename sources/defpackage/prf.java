package defpackage;
public final class prf implements Runnable {
    public final byte a;
    public final qrf b;

    public prf(qrf qrfVar, byte b) {
        this.a = b;
        this.b = qrfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qrf qrfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new prf(qrfVar, (byte) 1));
                return;
            default:
                qrfVar.a();
                return;
        }
    }
}
