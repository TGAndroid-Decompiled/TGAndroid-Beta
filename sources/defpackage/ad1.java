package defpackage;
public final class ad1 implements Runnable {
    public final byte a;
    public final ajb b;

    public ad1(ajb ajbVar, byte b) {
        this.a = b;
        this.b = ajbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ajb ajbVar = this.b;
        switch (b) {
            case 0:
                ajbVar.n();
                return;
            case 1:
                ajbVar.K0 = false;
                ajbVar.L0 = Integer.MIN_VALUE;
                ajbVar.invalidate();
                ajbVar.S0.setVisibility(0);
                ajbVar.T0.setVisibility(0);
                return;
            default:
                kjb kjbVar = ajbVar.S1;
                zib zibVar = kjbVar.Y0;
                if (zibVar != null) {
                    zibVar.P = false;
                    zibVar.b();
                    zib zibVar2 = kjbVar.Y0;
                    zibVar2.m(0L);
                    e0c e0cVar = zibVar2.G;
                    if (e0cVar != null) {
                        e0cVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
