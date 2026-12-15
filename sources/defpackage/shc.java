package defpackage;
public final class shc implements Runnable {
    public final byte a;
    public final xhc b;
    public final byte[] c;

    public shc(xhc xhcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = xhcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                xhcVar.n0(bArr);
                return;
            default:
                xhcVar.x0();
                xhcVar.V = bArr;
                xhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                xhc xhcVar2 = new xhc(9, xhcVar.U);
                xhcVar2.K = xhcVar.K;
                xhcVar2.J = xhcVar.J;
                xhcVar.presentFragment(xhcVar2, true);
                return;
        }
    }
}
