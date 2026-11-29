package defpackage;
public final class rdb implements Runnable {
    public final byte a = 1;
    public final sdb b;
    public final Runnable c;
    public final boolean d;

    public rdb(sdb sdbVar, Runnable runnable, boolean z) {
        this.b = sdbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        sdb sdbVar = this.b;
        switch (b) {
            case 0:
                sdbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                seb sebVar = sdbVar.a;
                ai5 ai5Var = sebVar.U0;
                if (z) {
                    i = 2131744282;
                } else {
                    i = 2131744283;
                }
                ai5Var.a.t(nd6.M0(i, null), false, true);
                ai5Var.invalidate();
                sebVar.f(true, true);
                sebVar.d0(true);
                sebVar.J0.a(false, true);
                sebVar.K0.b(true, true);
                sebVar.i0(true, true);
                return;
        }
    }

    public rdb(sdb sdbVar, boolean z, Runnable runnable) {
        this.b = sdbVar;
        this.d = z;
        this.c = runnable;
    }
}
