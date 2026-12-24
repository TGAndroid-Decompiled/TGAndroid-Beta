package defpackage;
public final class rub implements Runnable {
    public final byte a = 1;
    public final sub b;
    public final Runnable c;
    public final boolean d;

    public rub(sub subVar, Runnable runnable, boolean z) {
        this.b = subVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        sub subVar = this.b;
        switch (b) {
            case 0:
                subVar.g(runnable, z);
                return;
            default:
                runnable.run();
                svb svbVar = subVar.a;
                ss5 ss5Var = svbVar.X0;
                if (z) {
                    i = 2131744107;
                } else {
                    i = 2131744108;
                }
                ss5Var.a.t(xo6.M0(i, null), false, true);
                ss5Var.invalidate();
                svbVar.f(true, true);
                svbVar.d0(true);
                svbVar.M0.a(false, true);
                svbVar.N0.b(true, true);
                svbVar.i0(true, true);
                return;
        }
    }

    public rub(sub subVar, boolean z, Runnable runnable) {
        this.b = subVar;
        this.d = z;
        this.c = runnable;
    }
}
