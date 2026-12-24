package defpackage;
public final class fd1 implements Runnable {
    public final byte a;
    public final onb b;

    public fd1(onb onbVar, byte b) {
        this.a = b;
        this.b = onbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        onb onbVar = this.b;
        switch (b) {
            case 0:
                onbVar.n();
                return;
            case 1:
                onbVar.K0 = false;
                onbVar.L0 = Integer.MIN_VALUE;
                onbVar.invalidate();
                onbVar.S0.setVisibility(0);
                onbVar.T0.setVisibility(0);
                return;
            default:
                xnb xnbVar = onbVar.S1;
                nnb nnbVar = xnbVar.Y0;
                if (nnbVar != null) {
                    nnbVar.P = false;
                    nnbVar.b();
                    nnb nnbVar2 = xnbVar.Y0;
                    nnbVar2.m(0L);
                    m5c m5cVar = nnbVar2.G;
                    if (m5cVar != null) {
                        m5cVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
