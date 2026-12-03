package defpackage;
public final class uc1 implements Runnable {
    public final byte a;
    public final dhb b;

    public uc1(dhb dhbVar, byte b) {
        this.a = b;
        this.b = dhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dhb dhbVar = this.b;
        switch (b) {
            case 0:
                dhbVar.n();
                return;
            case 1:
                dhbVar.K0 = false;
                dhbVar.L0 = Integer.MIN_VALUE;
                dhbVar.invalidate();
                dhbVar.S0.setVisibility(0);
                dhbVar.T0.setVisibility(0);
                return;
            default:
                nhb nhbVar = dhbVar.S1;
                chb chbVar = nhbVar.Y0;
                if (chbVar != null) {
                    chbVar.P = false;
                    chbVar.b();
                    chb chbVar2 = nhbVar.Y0;
                    chbVar2.m(0L);
                    hyb hybVar = chbVar2.G;
                    if (hybVar != null) {
                        hybVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
