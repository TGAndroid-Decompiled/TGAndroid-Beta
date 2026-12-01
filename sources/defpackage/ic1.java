package defpackage;
public final class ic1 implements Runnable {
    public final byte a;
    public final hgb b;

    public ic1(hgb hgbVar, byte b) {
        this.a = b;
        this.b = hgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hgb hgbVar = this.b;
        switch (b) {
            case 0:
                hgbVar.n();
                return;
            case 1:
                hgbVar.K0 = false;
                hgbVar.L0 = Integer.MIN_VALUE;
                hgbVar.invalidate();
                hgbVar.S0.setVisibility(0);
                hgbVar.T0.setVisibility(0);
                return;
            default:
                rgb rgbVar = hgbVar.S1;
                ggb ggbVar = rgbVar.Y0;
                if (ggbVar != null) {
                    ggbVar.P = false;
                    ggbVar.b();
                    ggb ggbVar2 = rgbVar.Y0;
                    ggbVar2.m(0L);
                    kxb kxbVar = ggbVar2.G;
                    if (kxbVar != null) {
                        kxbVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
