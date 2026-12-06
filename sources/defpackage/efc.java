package defpackage;
public final class efc implements Runnable {
    public final byte a;
    public final lfc b;
    public final byte[] c;

    public efc(lfc lfcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = lfcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                lfcVar.s0(bArr);
                return;
            default:
                lfcVar.B0();
                lfcVar.W = bArr;
                lfcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                lfc lfcVar2 = new lfc(9, lfcVar.V);
                lfcVar2.I = lfcVar.I;
                lfcVar2.H = lfcVar.H;
                lfcVar.presentFragment(lfcVar2, true);
                return;
        }
    }
}
