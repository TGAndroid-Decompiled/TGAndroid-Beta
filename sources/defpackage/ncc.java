package defpackage;
public final class ncc implements Runnable {
    public final byte a;
    public final ucc b;
    public final byte[] c;

    public ncc(ucc uccVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = uccVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                uccVar.s0(bArr);
                return;
            default:
                uccVar.B0();
                uccVar.W = bArr;
                uccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                ucc uccVar2 = new ucc(9, uccVar.V);
                uccVar2.I = uccVar.I;
                uccVar2.H = uccVar.H;
                uccVar.presentFragment(uccVar2, true);
                return;
        }
    }
}
