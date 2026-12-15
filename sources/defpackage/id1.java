package defpackage;
public final class id1 implements Runnable {
    public final byte a;
    public final plb b;

    public id1(plb plbVar, byte b) {
        this.a = b;
        this.b = plbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        plb plbVar = this.b;
        switch (b) {
            case 0:
                plbVar.n();
                return;
            case 1:
                plbVar.K0 = false;
                plbVar.L0 = Integer.MIN_VALUE;
                plbVar.invalidate();
                plbVar.S0.setVisibility(0);
                plbVar.T0.setVisibility(0);
                return;
            default:
                zlb zlbVar = plbVar.S1;
                olb olbVar = zlbVar.Y0;
                if (olbVar != null) {
                    olbVar.P = false;
                    olbVar.b();
                    olb olbVar2 = zlbVar.Y0;
                    olbVar2.m(0L);
                    w2c w2cVar = olbVar2.G;
                    if (w2cVar != null) {
                        w2cVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
