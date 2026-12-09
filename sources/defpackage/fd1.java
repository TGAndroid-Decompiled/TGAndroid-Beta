package defpackage;
public final class fd1 implements Runnable {
    public final byte a;
    public final wjb b;

    public fd1(wjb wjbVar, byte b) {
        this.a = b;
        this.b = wjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wjb wjbVar = this.b;
        switch (b) {
            case 0:
                wjbVar.n();
                return;
            case 1:
                wjbVar.K0 = false;
                wjbVar.L0 = Integer.MIN_VALUE;
                wjbVar.invalidate();
                wjbVar.S0.setVisibility(0);
                wjbVar.T0.setVisibility(0);
                return;
            default:
                gkb gkbVar = wjbVar.S1;
                vjb vjbVar = gkbVar.Y0;
                if (vjbVar != null) {
                    vjbVar.P = false;
                    vjbVar.b();
                    vjb vjbVar2 = gkbVar.Y0;
                    vjbVar2.m(0L);
                    y0c y0cVar = vjbVar2.G;
                    if (y0cVar != null) {
                        y0cVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
