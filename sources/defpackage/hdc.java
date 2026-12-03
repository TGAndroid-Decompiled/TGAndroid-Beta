package defpackage;
public final class hdc implements Runnable {
    public final byte a;
    public final odc b;
    public final byte[] c;

    public hdc(odc odcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = odcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                odcVar.s0(bArr);
                return;
            default:
                odcVar.B0();
                odcVar.W = bArr;
                odcVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                odc odcVar2 = new odc(9, odcVar.V);
                odcVar2.I = odcVar.I;
                odcVar2.H = odcVar.H;
                odcVar.presentFragment(odcVar2, true);
                return;
        }
    }
}
