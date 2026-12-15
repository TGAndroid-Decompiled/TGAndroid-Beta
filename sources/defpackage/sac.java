package defpackage;
public final class sac implements Runnable {
    public final byte a;
    public final kbc b;

    public sac(kbc kbcVar, byte b) {
        this.a = b;
        this.b = kbcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kbc kbcVar = this.b;
        switch (b) {
            case 0:
                if (kbcVar.i()) {
                    kbcVar.j();
                    return;
                }
                return;
            default:
                abc abcVar = kbcVar.K;
                abcVar.G1(true);
                yac yacVar = kbcVar.y;
                yacVar.G1(true);
                kbcVar.N.a(true, true);
                bm.Y3(yacVar);
                bm.Y3(abcVar);
                return;
        }
    }
}
