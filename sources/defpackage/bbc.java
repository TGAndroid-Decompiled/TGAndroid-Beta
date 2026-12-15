package defpackage;
public final class bbc implements Runnable {
    public final byte a;
    public final tbc b;

    public bbc(tbc tbcVar, byte b) {
        this.a = b;
        this.b = tbcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tbc tbcVar = this.b;
        switch (b) {
            case 0:
                if (tbcVar.i()) {
                    tbcVar.j();
                    return;
                }
                return;
            default:
                jbc jbcVar = tbcVar.K;
                jbcVar.G1(true);
                hbc hbcVar = tbcVar.y;
                hbcVar.G1(true);
                tbcVar.N.a(true, true);
                bm.Y3(hbcVar);
                bm.Y3(jbcVar);
                return;
        }
    }
}
