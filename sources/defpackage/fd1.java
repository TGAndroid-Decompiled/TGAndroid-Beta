package defpackage;
public final class fd1 implements Runnable {
    public final byte a;
    public final rjb b;

    public fd1(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rjb rjbVar = this.b;
        switch (b) {
            case 0:
                rjbVar.n();
                return;
            case 1:
                rjbVar.K0 = false;
                rjbVar.L0 = Integer.MIN_VALUE;
                rjbVar.invalidate();
                rjbVar.S0.setVisibility(0);
                rjbVar.T0.setVisibility(0);
                return;
            default:
                bkb bkbVar = rjbVar.S1;
                qjb qjbVar = bkbVar.Y0;
                if (qjbVar != null) {
                    qjbVar.P = false;
                    qjbVar.b();
                    qjb qjbVar2 = bkbVar.Y0;
                    qjbVar2.m(0L);
                    t0c t0cVar = qjbVar2.G;
                    if (t0cVar != null) {
                        t0cVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
