package defpackage;
public final class jac implements Runnable {
    public final byte a;
    public final rac b;
    public final byte[] c;

    public jac(rac racVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = racVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        rac racVar = this.b;
        switch (b) {
            case 0:
                racVar.s0(bArr);
                return;
            default:
                racVar.B0();
                racVar.W = bArr;
                racVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                rac racVar2 = new rac(9, racVar.V);
                racVar2.I = racVar.I;
                racVar2.H = racVar.H;
                racVar.presentFragment(racVar2, true);
                return;
        }
    }
}
