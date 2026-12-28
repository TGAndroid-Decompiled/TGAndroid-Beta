package defpackage;
public final class jd1 implements Runnable {
    public final byte a;
    public final njb b;

    public jd1(njb njbVar, byte b) {
        this.a = b;
        this.b = njbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        njb njbVar = this.b;
        switch (b) {
            case 0:
                njbVar.n();
                return;
            case 1:
                njbVar.N0 = false;
                njbVar.O0 = Integer.MIN_VALUE;
                njbVar.invalidate();
                njbVar.V0.setVisibility(0);
                njbVar.W0.setVisibility(0);
                return;
            default:
                xjb xjbVar = njbVar.V1;
                mjb mjbVar = xjbVar.b1;
                if (mjbVar != null) {
                    mjbVar.S = false;
                    mjbVar.b();
                    mjb mjbVar2 = xjbVar.b1;
                    mjbVar2.m(0L);
                    qne qneVar = mjbVar2.J;
                    if (qneVar != null) {
                        qneVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
