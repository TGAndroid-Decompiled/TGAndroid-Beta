package defpackage;
public final class frc implements Runnable {
    public final byte a;
    public final lrc b;
    public final byte[] c;

    public frc(lrc lrcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = lrcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        lrc lrcVar = this.b;
        switch (b) {
            case 0:
                lrcVar.t0(bArr);
                return;
            default:
                lrcVar.E0();
                lrcVar.Y = bArr;
                lrcVar.getMessagesController().B4(0L, "VALIDATE_PASSWORD");
                lrc lrcVar2 = new lrc(9, lrcVar.X);
                lrcVar2.N = lrcVar.N;
                lrcVar2.M = lrcVar.M;
                lrcVar.presentFragment(lrcVar2, true);
                return;
        }
    }
}
