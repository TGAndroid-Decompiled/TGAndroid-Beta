package defpackage;
public final class dbc implements Runnable {
    public final byte a;
    public final vbc b;

    public dbc(vbc vbcVar, byte b) {
        this.a = b;
        this.b = vbcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vbc vbcVar = this.b;
        switch (b) {
            case 0:
                if (vbcVar.i()) {
                    vbcVar.j();
                    return;
                }
                return;
            default:
                lbc lbcVar = vbcVar.K;
                lbcVar.G1(true);
                jbc jbcVar = vbcVar.y;
                jbcVar.G1(true);
                vbcVar.N.a(true, true);
                bm.Y3(jbcVar);
                bm.Y3(lbcVar);
                return;
        }
    }
}
