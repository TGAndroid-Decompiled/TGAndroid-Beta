package defpackage;
public final class sbe implements Runnable {
    public final byte a;
    public final ybe b;
    public final byte[] c;

    public sbe(ybe ybeVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = ybeVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        ybe ybeVar = this.b;
        switch (b) {
            case 0:
                ybeVar.u0(bArr);
                return;
            default:
                ybeVar.E0();
                ybeVar.Y = bArr;
                ybeVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                ybe ybeVar2 = new ybe(9, ybeVar.X);
                ybeVar2.N = ybeVar.N;
                ybeVar2.M = ybeVar.M;
                ybeVar.presentFragment(ybeVar2, true);
                return;
        }
    }
}
