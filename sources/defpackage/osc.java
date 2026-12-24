package defpackage;
public final class osc implements Runnable {
    public final byte a;
    public final usc b;
    public final byte[] c;

    public osc(usc uscVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = uscVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                uscVar.t0(bArr);
                return;
            default:
                uscVar.E0();
                uscVar.Y = bArr;
                uscVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                usc uscVar2 = new usc(9, uscVar.X);
                uscVar2.N = uscVar.N;
                uscVar2.M = uscVar.M;
                uscVar.presentFragment(uscVar2, true);
                return;
        }
    }
}
