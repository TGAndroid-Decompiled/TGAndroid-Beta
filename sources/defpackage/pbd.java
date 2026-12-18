package defpackage;
public final class pbd implements Runnable {
    public final byte a;
    public final qbd b;

    public pbd(qbd qbdVar, byte b) {
        this.a = b;
        this.b = qbdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qbd qbdVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new pbd(qbdVar, (byte) 1));
                return;
            default:
                qbdVar.a();
                return;
        }
    }
}
