package defpackage;
public final class kub implements Runnable {
    public final byte a = 1;
    public final lub b;
    public final Runnable c;
    public final boolean d;

    public kub(lub lubVar, Runnable runnable, boolean z) {
        this.b = lubVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        lub lubVar = this.b;
        switch (b) {
            case 0:
                lubVar.g(runnable, z);
                return;
            default:
                runnable.run();
                lvb lvbVar = lubVar.a;
                js5 js5Var = lvbVar.X0;
                if (z) {
                    i = 2131744110;
                } else {
                    i = 2131744111;
                }
                js5Var.a.t(qo6.M0(i, null), false, true);
                js5Var.invalidate();
                lvbVar.f(true, true);
                lvbVar.d0(true);
                lvbVar.M0.a(false, true);
                lvbVar.N0.b(true, true);
                lvbVar.i0(true, true);
                return;
        }
    }

    public kub(lub lubVar, boolean z, Runnable runnable) {
        this.b = lubVar;
        this.d = z;
        this.c = runnable;
    }
}
