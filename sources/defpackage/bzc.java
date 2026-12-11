package defpackage;
public final class bzc implements Runnable {
    public final byte a;
    public final czc b;

    public bzc(czc czcVar, byte b) {
        this.a = b;
        this.b = czcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        czc czcVar = this.b;
        switch (b) {
            case 0:
                am.f3(new bzc(czcVar, (byte) 1));
                return;
            default:
                czcVar.a();
                return;
        }
    }
}
