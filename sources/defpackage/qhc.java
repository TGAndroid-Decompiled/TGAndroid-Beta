package defpackage;
public final class qhc implements Runnable {
    public final byte a;
    public final vhc b;
    public final byte[] c;

    public qhc(vhc vhcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.n0(bArr);
                return;
            default:
                vhcVar.x0();
                vhcVar.V = bArr;
                vhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                vhc vhcVar2 = new vhc(9, vhcVar.U);
                vhcVar2.K = vhcVar.K;
                vhcVar2.J = vhcVar.J;
                vhcVar.presentFragment(vhcVar2, true);
                return;
        }
    }
}
