package defpackage;
public final class rcd implements Runnable {
    public final byte a;
    public final scd b;

    public rcd(scd scdVar, byte b) {
        this.a = b;
        this.b = scdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        scd scdVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new rcd(scdVar, (byte) 1));
                return;
            default:
                scdVar.a();
                return;
        }
    }
}
