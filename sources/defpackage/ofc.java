package defpackage;
public final class ofc implements Runnable {
    public final byte a;
    public final tfc b;
    public final byte[] c;

    public ofc(tfc tfcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = tfcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                tfcVar.n0(bArr);
                return;
            default:
                tfcVar.x0();
                tfcVar.V = bArr;
                tfcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                tfc tfcVar2 = new tfc(9, tfcVar.U);
                tfcVar2.K = tfcVar.K;
                tfcVar2.J = tfcVar.J;
                tfcVar.presentFragment(tfcVar2, true);
                return;
        }
    }
}
