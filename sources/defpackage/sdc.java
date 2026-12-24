package defpackage;
public final class sdc implements Runnable {
    public final byte a;
    public final kec b;

    public sdc(kec kecVar, byte b) {
        this.a = b;
        this.b = kecVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kec kecVar = this.b;
        switch (b) {
            case 0:
                if (kecVar.i()) {
                    kecVar.j();
                    return;
                }
                return;
            default:
                aec aecVar = kecVar.K;
                aecVar.H1(true);
                ydc ydcVar = kecVar.y;
                ydcVar.H1(true);
                kecVar.N.a(true, true);
                bm.Z3(ydcVar);
                bm.Z3(aecVar);
                return;
        }
    }
}
