package defpackage;
public final class idb implements Runnable {
    public final byte a = 1;
    public final jdb b;
    public final Runnable c;
    public final boolean d;

    public idb(jdb jdbVar, Runnable runnable, boolean z) {
        this.b = jdbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                jdbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                jeb jebVar = jdbVar.a;
                fh5 fh5Var = jebVar.U0;
                if (z) {
                    i = 2131744306;
                } else {
                    i = 2131744307;
                }
                fh5Var.a.t(sc6.M0(i, null), false, true);
                fh5Var.invalidate();
                jebVar.f(true, true);
                jebVar.d0(true);
                jebVar.J0.a(false, true);
                jebVar.K0.b(true, true);
                jebVar.i0(true, true);
                return;
        }
    }

    public idb(jdb jdbVar, boolean z, Runnable runnable) {
        this.b = jdbVar;
        this.d = z;
        this.c = runnable;
    }
}
