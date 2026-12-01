package defpackage;
public final class ic1 implements Runnable {
    public final byte a;
    public final lgb b;

    public ic1(lgb lgbVar, byte b) {
        this.a = b;
        this.b = lgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lgb lgbVar = this.b;
        switch (b) {
            case 0:
                lgbVar.n();
                return;
            case 1:
                lgbVar.K0 = false;
                lgbVar.L0 = Integer.MIN_VALUE;
                lgbVar.invalidate();
                lgbVar.S0.setVisibility(0);
                lgbVar.T0.setVisibility(0);
                return;
            default:
                vgb vgbVar = lgbVar.S1;
                kgb kgbVar = vgbVar.Y0;
                if (kgbVar != null) {
                    kgbVar.P = false;
                    kgbVar.b();
                    kgb kgbVar2 = vgbVar.Y0;
                    kgbVar2.m(0L);
                    pxb pxbVar = kgbVar2.G;
                    if (pxbVar != null) {
                        pxbVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
