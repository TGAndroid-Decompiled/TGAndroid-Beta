package defpackage;
public final class lcc implements Runnable {
    public final byte a;
    public final scc b;
    public final byte[] c;

    public lcc(scc sccVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = sccVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                sccVar.r0(bArr);
                return;
            default:
                sccVar.A0();
                sccVar.W = bArr;
                sccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                scc sccVar2 = new scc(9, sccVar.V);
                sccVar2.I = sccVar.I;
                sccVar2.H = sccVar.H;
                sccVar.presentFragment(sccVar2, true);
                return;
        }
    }
}
