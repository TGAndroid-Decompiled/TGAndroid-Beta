package defpackage;
public final class qlc implements Runnable {
    public final byte a;
    public final imc b;

    public qlc(imc imcVar, byte b) {
        this.a = b;
        this.b = imcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        imc imcVar = this.b;
        switch (b) {
            case 0:
                if (imcVar.i()) {
                    imcVar.j();
                    return;
                }
                return;
            default:
                ylc ylcVar = imcVar.N;
                ylcVar.H1(true);
                wlc wlcVar = imcVar.y;
                wlcVar.H1(true);
                imcVar.Q.a(true, true);
                cn.Z3(wlcVar);
                cn.Z3(ylcVar);
                return;
        }
    }
}
