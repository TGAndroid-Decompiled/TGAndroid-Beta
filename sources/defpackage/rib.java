package defpackage;
public final class rib implements Runnable {
    public final byte a;
    public final xjb b;

    public rib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.j0(false);
                xjbVar.i2 = null;
                return;
            case 1:
                xjbVar.j0(false);
                xjbVar.i2 = null;
                return;
            default:
                xjbVar.T();
                return;
        }
    }
}
