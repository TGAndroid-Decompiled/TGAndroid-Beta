package defpackage;
public final class rwc implements Runnable {
    public final byte a;
    public final swc b;

    public rwc(swc swcVar, byte b) {
        this.a = b;
        this.b = swcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        swc swcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new rwc(swcVar, (byte) 1));
                return;
            default:
                swcVar.a();
                return;
        }
    }
}
