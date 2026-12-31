package defpackage;
public final class ief implements Runnable {
    public final byte a;
    public final nef b;
    public final byte[] c;

    public ief(nef nefVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = nefVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                nefVar.t0(bArr);
                return;
            default:
                nefVar.D0();
                nefVar.Y = bArr;
                nefVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                nef nefVar2 = new nef(9, nefVar.X);
                nefVar2.N = nefVar.N;
                nefVar2.M = nefVar.M;
                nefVar.presentFragment(nefVar2, true);
                return;
        }
    }
}
