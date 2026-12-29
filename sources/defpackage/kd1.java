package defpackage;
public final class kd1 implements Runnable {
    public final byte a;
    public final ilb b;

    public kd1(ilb ilbVar, byte b) {
        this.a = b;
        this.b = ilbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ilb ilbVar = this.b;
        switch (b) {
            case 0:
                ilbVar.n();
                return;
            case 1:
                ilbVar.N0 = false;
                ilbVar.O0 = Integer.MIN_VALUE;
                ilbVar.invalidate();
                ilbVar.V0.setVisibility(0);
                ilbVar.W0.setVisibility(0);
                return;
            default:
                rlb rlbVar = ilbVar.V1;
                hlb hlbVar = rlbVar.b1;
                if (hlbVar != null) {
                    hlbVar.S = false;
                    hlbVar.b();
                    hlb hlbVar2 = rlbVar.b1;
                    hlbVar2.m(0L);
                    rqe rqeVar = hlbVar2.J;
                    if (rqeVar != null) {
                        rqeVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
