package defpackage;
public final class id1 implements Runnable {
    public final byte a;
    public final nlb b;

    public id1(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.n();
                return;
            case 1:
                nlbVar.K0 = false;
                nlbVar.L0 = Integer.MIN_VALUE;
                nlbVar.invalidate();
                nlbVar.S0.setVisibility(0);
                nlbVar.T0.setVisibility(0);
                return;
            default:
                xlb xlbVar = nlbVar.S1;
                mlb mlbVar = xlbVar.Y0;
                if (mlbVar != null) {
                    mlbVar.P = false;
                    mlbVar.b();
                    mlb mlbVar2 = xlbVar.Y0;
                    mlbVar2.m(0L);
                    u2c u2cVar = mlbVar2.G;
                    if (u2cVar != null) {
                        u2cVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
