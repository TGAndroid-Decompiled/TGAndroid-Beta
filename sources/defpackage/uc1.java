package defpackage;
public final class uc1 implements Runnable {
    public final byte a;
    public final ehb b;

    public uc1(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                ehbVar.n();
                return;
            case 1:
                ehbVar.K0 = false;
                ehbVar.L0 = Integer.MIN_VALUE;
                ehbVar.invalidate();
                ehbVar.S0.setVisibility(0);
                ehbVar.T0.setVisibility(0);
                return;
            default:
                ohb ohbVar = ehbVar.S1;
                dhb dhbVar = ohbVar.Y0;
                if (dhbVar != null) {
                    dhbVar.P = false;
                    dhbVar.b();
                    dhb dhbVar2 = ohbVar.Y0;
                    dhbVar2.m(0L);
                    iyb iybVar = dhbVar2.G;
                    if (iybVar != null) {
                        iybVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
