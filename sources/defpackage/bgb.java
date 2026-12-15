package defpackage;
public final class bgb implements Runnable {
    public final byte a;
    public final dgb b;

    public bgb(dgb dgbVar, byte b) {
        this.a = b;
        this.b = dgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dgb dgbVar = this.b;
        switch (b) {
            case 0:
                dgbVar.e();
                return;
            default:
                dgbVar.b();
                return;
        }
    }
}
