package defpackage;
public final class joa implements Runnable {
    public final byte a;
    public final loa b;

    public joa(loa loaVar, byte b) {
        this.a = b;
        this.b = loaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        loa loaVar = this.b;
        switch (b) {
            case 0:
                loaVar.post(new joa(loaVar, (byte) 1));
                return;
            default:
                loaVar.c0.N0 = true;
                loaVar.I.clear();
                loaVar.J.clear();
                loaVar.K.clear();
                loaVar.invalidate();
                return;
        }
    }
}
