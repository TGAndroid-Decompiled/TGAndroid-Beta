package defpackage;
public final class hhc implements Runnable {
    public final byte a;
    public final mhc b;
    public final byte[] c;

    public hhc(mhc mhcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = mhcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                mhcVar.n0(bArr);
                return;
            default:
                mhcVar.x0();
                mhcVar.V = bArr;
                mhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                mhc mhcVar2 = new mhc(9, mhcVar.U);
                mhcVar2.K = mhcVar.K;
                mhcVar2.J = mhcVar.J;
                mhcVar.presentFragment(mhcVar2, true);
                return;
        }
    }
}
