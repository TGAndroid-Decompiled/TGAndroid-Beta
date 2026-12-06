package defpackage;
public final class qyc implements Runnable {
    public final byte a;
    public final ryc b;

    public qyc(ryc rycVar, byte b) {
        this.a = b;
        this.b = rycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new qyc(rycVar, (byte) 1));
                return;
            default:
                rycVar.a();
                return;
        }
    }
}
