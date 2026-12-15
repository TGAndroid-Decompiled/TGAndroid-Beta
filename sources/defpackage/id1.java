package defpackage;
public final class id1 implements Runnable {
    public final byte a;
    public final dlb b;

    public id1(dlb dlbVar, byte b) {
        this.a = b;
        this.b = dlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dlb dlbVar = this.b;
        switch (b) {
            case 0:
                dlbVar.n();
                return;
            case 1:
                dlbVar.K0 = false;
                dlbVar.L0 = Integer.MIN_VALUE;
                dlbVar.invalidate();
                dlbVar.S0.setVisibility(0);
                dlbVar.T0.setVisibility(0);
                return;
            default:
                nlb nlbVar = dlbVar.S1;
                clb clbVar = nlbVar.Y0;
                if (clbVar != null) {
                    clbVar.P = false;
                    clbVar.b();
                    clb clbVar2 = nlbVar.Y0;
                    clbVar2.m(0L);
                    k2c k2cVar = clbVar2.G;
                    if (k2cVar != null) {
                        k2cVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
