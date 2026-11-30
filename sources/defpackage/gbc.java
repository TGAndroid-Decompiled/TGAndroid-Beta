package defpackage;
public final class gbc implements Runnable {
    public final byte a;
    public final nbc b;
    public final byte[] c;

    public gbc(nbc nbcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = nbcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                nbcVar.r0(bArr);
                return;
            default:
                nbcVar.A0();
                nbcVar.W = bArr;
                nbcVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                nbc nbcVar2 = new nbc(9, nbcVar.V);
                nbcVar2.I = nbcVar.I;
                nbcVar2.H = nbcVar.H;
                nbcVar.presentFragment(nbcVar2, true);
                return;
        }
    }
}
