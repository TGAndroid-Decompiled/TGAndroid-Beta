package defpackage;
public final class icc implements Runnable {
    public final byte a;
    public final pcc b;
    public final byte[] c;

    public icc(pcc pccVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = pccVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        pcc pccVar = this.b;
        switch (b) {
            case 0:
                pccVar.r0(bArr);
                return;
            default:
                pccVar.A0();
                pccVar.W = bArr;
                pccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                pcc pccVar2 = new pcc(9, pccVar.V);
                pccVar2.I = pccVar.I;
                pccVar2.H = pccVar.H;
                pccVar.presentFragment(pccVar2, true);
                return;
        }
    }
}
