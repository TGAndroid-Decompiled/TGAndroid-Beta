package defpackage;
public final class idc implements Runnable {
    public final byte a;
    public final pdc b;
    public final byte[] c;

    public idc(pdc pdcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = pdcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pdcVar.s0(bArr);
                return;
            default:
                pdcVar.B0();
                pdcVar.W = bArr;
                pdcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                pdc pdcVar2 = new pdc(9, pdcVar.V);
                pdcVar2.I = pdcVar.I;
                pdcVar2.H = pdcVar.H;
                pdcVar.presentFragment(pdcVar2, true);
                return;
        }
    }
}
