package defpackage;
public final class iyb implements Runnable {
    public final byte a;
    public final qyb b;

    public iyb(qyb qybVar, byte b) {
        this.a = b;
        this.b = qybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qyb qybVar = this.b;
        switch (b) {
            case 0:
                qybVar.b(false);
                return;
            case 1:
                qybVar.c();
                return;
            default:
                qybVar.b(false);
                return;
        }
    }
}
