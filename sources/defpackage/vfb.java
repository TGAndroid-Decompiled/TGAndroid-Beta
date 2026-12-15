package defpackage;
public final class vfb implements Runnable {
    public final byte a;
    public final xfb b;

    public vfb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.e();
                return;
            default:
                xfbVar.b();
                return;
        }
    }
}
