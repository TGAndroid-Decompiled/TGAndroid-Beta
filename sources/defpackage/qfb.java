package defpackage;
public final class qfb implements Runnable {
    public final byte a = 1;
    public final rfb b;
    public final Runnable c;
    public final boolean d;

    public qfb(rfb rfbVar, Runnable runnable, boolean z) {
        this.b = rfbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                rfbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                rgb rgbVar = rfbVar.a;
                gj5 gj5Var = rgbVar.U0;
                if (z) {
                    i = 2131744306;
                } else {
                    i = 2131744307;
                }
                gj5Var.a.t(ue6.M0(i, null), false, true);
                gj5Var.invalidate();
                rgbVar.f(true, true);
                rgbVar.d0(true);
                rgbVar.J0.a(false, true);
                rgbVar.K0.b(true, true);
                rgbVar.i0(true, true);
                return;
        }
    }

    public qfb(rfb rfbVar, boolean z, Runnable runnable) {
        this.b = rfbVar;
        this.d = z;
        this.c = runnable;
    }
}
