package defpackage;
public final class ngb implements Runnable {
    public final byte a = 1;
    public final ogb b;
    public final Runnable c;
    public final boolean d;

    public ngb(ogb ogbVar, Runnable runnable, boolean z) {
        this.b = ogbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        ogb ogbVar = this.b;
        switch (b) {
            case 0:
                ogbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                ohb ohbVar = ogbVar.a;
                bk5 bk5Var = ohbVar.U0;
                if (z) {
                    i = 2131744300;
                } else {
                    i = 2131744301;
                }
                bk5Var.a.t(pf6.M0(i, null), false, true);
                bk5Var.invalidate();
                ohbVar.f(true, true);
                ohbVar.d0(true);
                ohbVar.J0.a(false, true);
                ohbVar.K0.b(true, true);
                ohbVar.i0(true, true);
                return;
        }
    }

    public ngb(ogb ogbVar, boolean z, Runnable runnable) {
        this.b = ogbVar;
        this.d = z;
        this.c = runnable;
    }
}
