package defpackage;
public final class vhb implements Runnable {
    public final byte a;
    public final xhb b;

    public vhb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                xhbVar.e();
                return;
            default:
                xhbVar.b();
                return;
        }
    }
}
