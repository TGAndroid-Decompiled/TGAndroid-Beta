package defpackage;
public final class ohc implements Runnable {
    public final byte a;
    public final thc b;
    public final byte[] c;

    public ohc(thc thcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = thcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                thcVar.n0(bArr);
                return;
            default:
                thcVar.x0();
                thcVar.V = bArr;
                thcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                thc thcVar2 = new thc(9, thcVar.U);
                thcVar2.K = thcVar.K;
                thcVar2.J = thcVar.J;
                thcVar.presentFragment(thcVar2, true);
                return;
        }
    }
}
