package defpackage;
public final class pka implements Runnable {
    public final byte a;
    public final rka b;

    public pka(rka rkaVar, byte b) {
        this.a = b;
        this.b = rkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rka rkaVar = this.b;
        switch (b) {
            case 0:
                rkaVar.post(new pka(rkaVar, (byte) 1));
                return;
            default:
                rkaVar.c0.N0 = true;
                rkaVar.I.clear();
                rkaVar.J.clear();
                rkaVar.K.clear();
                rkaVar.invalidate();
                return;
        }
    }
}
