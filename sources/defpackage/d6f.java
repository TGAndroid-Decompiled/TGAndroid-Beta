package defpackage;
public final class d6f implements Runnable {
    public final byte a;
    public final i6f b;
    public final byte[] c;

    public d6f(i6f i6fVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = i6fVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        i6f i6fVar = this.b;
        switch (b) {
            case 0:
                i6fVar.u0(bArr);
                return;
            default:
                i6fVar.E0();
                i6fVar.Y = bArr;
                i6fVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                i6f i6fVar2 = new i6f(9, i6fVar.X);
                i6fVar2.N = i6fVar.N;
                i6fVar2.M = i6fVar.M;
                i6fVar.presentFragment(i6fVar2, true);
                return;
        }
    }
}
