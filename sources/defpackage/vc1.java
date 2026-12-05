package defpackage;
public final class vc1 implements Runnable {
    public final byte a;
    public final rib b;

    public vc1(rib ribVar, byte b) {
        this.a = b;
        this.b = ribVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rib ribVar = this.b;
        switch (b) {
            case 0:
                ribVar.n();
                return;
            case 1:
                ribVar.K0 = false;
                ribVar.L0 = Integer.MIN_VALUE;
                ribVar.invalidate();
                ribVar.S0.setVisibility(0);
                ribVar.T0.setVisibility(0);
                return;
            default:
                bjb bjbVar = ribVar.S1;
                qib qibVar = bjbVar.Y0;
                if (qibVar != null) {
                    qibVar.P = false;
                    qibVar.b();
                    qib qibVar2 = bjbVar.Y0;
                    qibVar2.m(0L);
                    xzb xzbVar = qibVar2.G;
                    if (xzbVar != null) {
                        xzbVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
