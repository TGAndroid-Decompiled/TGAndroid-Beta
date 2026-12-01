package defpackage;
public final class ic1 implements Runnable {
    public final byte a;
    public final kgb b;

    public ic1(kgb kgbVar, byte b) {
        this.a = b;
        this.b = kgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kgb kgbVar = this.b;
        switch (b) {
            case 0:
                kgbVar.n();
                return;
            case 1:
                kgbVar.K0 = false;
                kgbVar.L0 = Integer.MIN_VALUE;
                kgbVar.invalidate();
                kgbVar.S0.setVisibility(0);
                kgbVar.T0.setVisibility(0);
                return;
            default:
                ugb ugbVar = kgbVar.S1;
                jgb jgbVar = ugbVar.Y0;
                if (jgbVar != null) {
                    jgbVar.P = false;
                    jgbVar.b();
                    jgb jgbVar2 = ugbVar.Y0;
                    jgbVar2.m(0L);
                    nxb nxbVar = jgbVar2.G;
                    if (nxbVar != null) {
                        nxbVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
