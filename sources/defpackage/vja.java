package defpackage;
public final class vja implements Runnable {
    public final byte a;
    public final xja b;

    public vja(xja xjaVar, byte b) {
        this.a = b;
        this.b = xjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xja xjaVar = this.b;
        switch (b) {
            case 0:
                xjaVar.post(new vja(xjaVar, (byte) 1));
                return;
            default:
                xjaVar.c0.N0 = true;
                xjaVar.I.clear();
                xjaVar.J.clear();
                xjaVar.K.clear();
                xjaVar.invalidate();
                return;
        }
    }
}
