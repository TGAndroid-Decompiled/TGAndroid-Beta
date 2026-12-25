package defpackage;
public final class ttb implements Runnable {
    public final byte a = 1;
    public final utb b;
    public final Runnable c;
    public final boolean d;

    public ttb(utb utbVar, Runnable runnable, boolean z) {
        this.b = utbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        utb utbVar = this.b;
        switch (b) {
            case 0:
                utbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                uub uubVar = utbVar.a;
                os5 os5Var = uubVar.X0;
                if (z) {
                    i = 2131744110;
                } else {
                    i = 2131744111;
                }
                os5Var.a.t(uo6.M0(i, null), false, true);
                os5Var.invalidate();
                uubVar.f(true, true);
                uubVar.d0(true);
                uubVar.M0.a(false, true);
                uubVar.N0.b(true, true);
                uubVar.i0(true, true);
                return;
        }
    }

    public ttb(utb utbVar, boolean z, Runnable runnable) {
        this.b = utbVar;
        this.d = z;
        this.c = runnable;
    }
}
