package defpackage;
public final class swc implements Runnable {
    public final byte a;
    public final twc b;

    public swc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new swc(twcVar, (byte) 1));
                return;
            default:
                twcVar.a();
                return;
        }
    }
}
