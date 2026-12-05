package defpackage;
public final class aib implements Runnable {
    public final byte a = 1;
    public final bib b;
    public final Runnable c;
    public final boolean d;

    public aib(bib bibVar, Runnable runnable, boolean z) {
        this.b = bibVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        bib bibVar = this.b;
        switch (b) {
            case 0:
                bibVar.g(runnable, z);
                return;
            default:
                runnable.run();
                bjb bjbVar = bibVar.a;
                kk5 kk5Var = bjbVar.U0;
                if (z) {
                    i = 2131744255;
                } else {
                    i = 2131744256;
                }
                kk5Var.a.t(ag6.M0(i, null), false, true);
                kk5Var.invalidate();
                bjbVar.f(true, true);
                bjbVar.d0(true);
                bjbVar.J0.a(false, true);
                bjbVar.K0.b(true, true);
                bjbVar.i0(true, true);
                return;
        }
    }

    public aib(bib bibVar, boolean z, Runnable runnable) {
        this.b = bibVar;
        this.d = z;
        this.c = runnable;
    }
}
