package defpackage;
public final class gkc implements Runnable {
    public final byte a;
    public final lkc b;
    public final byte[] c;

    public gkc(lkc lkcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = lkcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        lkc lkcVar = this.b;
        switch (b) {
            case 0:
                lkcVar.m0(bArr);
                return;
            default:
                lkcVar.x0();
                lkcVar.V = bArr;
                lkcVar.getMessagesController().y4(0L, "VALIDATE_PASSWORD");
                lkc lkcVar2 = new lkc(9, lkcVar.U);
                lkcVar2.K = lkcVar.K;
                lkcVar2.J = lkcVar.J;
                lkcVar.presentFragment(lkcVar2, true);
                return;
        }
    }
}
