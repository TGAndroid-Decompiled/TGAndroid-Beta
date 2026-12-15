package defpackage;
public final class id1 implements Runnable {
    public final byte a;
    public final klb b;

    public id1(klb klbVar, byte b) {
        this.a = b;
        this.b = klbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        klb klbVar = this.b;
        switch (b) {
            case 0:
                klbVar.n();
                return;
            case 1:
                klbVar.K0 = false;
                klbVar.L0 = Integer.MIN_VALUE;
                klbVar.invalidate();
                klbVar.S0.setVisibility(0);
                klbVar.T0.setVisibility(0);
                return;
            default:
                ulb ulbVar = klbVar.S1;
                jlb jlbVar = ulbVar.Y0;
                if (jlbVar != null) {
                    jlbVar.P = false;
                    jlbVar.b();
                    jlb jlbVar2 = ulbVar.Y0;
                    jlbVar2.m(0L);
                    s2c s2cVar = jlbVar2.G;
                    if (s2cVar != null) {
                        s2cVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
