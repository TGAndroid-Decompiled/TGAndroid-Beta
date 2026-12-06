package defpackage;
public final class jib implements Runnable {
    public final byte a = 1;
    public final kib b;
    public final Runnable c;
    public final boolean d;

    public jib(kib kibVar, Runnable runnable, boolean z) {
        this.b = kibVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        kib kibVar = this.b;
        switch (b) {
            case 0:
                kibVar.g(runnable, z);
                return;
            default:
                runnable.run();
                kjb kjbVar = kibVar.a;
                qk5 qk5Var = kjbVar.U0;
                if (z) {
                    i = 2131744256;
                } else {
                    i = 2131744257;
                }
                qk5Var.a.t(fg6.M0(i, null), false, true);
                qk5Var.invalidate();
                kjbVar.f(true, true);
                kjbVar.d0(true);
                kjbVar.J0.a(false, true);
                kjbVar.K0.b(true, true);
                kjbVar.i0(true, true);
                return;
        }
    }

    public jib(kib kibVar, boolean z, Runnable runnable) {
        this.b = kibVar;
        this.d = z;
        this.c = runnable;
    }
}
