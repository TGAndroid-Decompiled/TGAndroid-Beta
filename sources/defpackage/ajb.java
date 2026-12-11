package defpackage;
public final class ajb implements Runnable {
    public final byte a = 1;
    public final bjb b;
    public final Runnable c;
    public final boolean d;

    public ajb(bjb bjbVar, Runnable runnable, boolean z) {
        this.b = bjbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                bkb bkbVar = bjbVar.a;
                tl5 tl5Var = bkbVar.U0;
                if (z) {
                    i = 2131744233;
                } else {
                    i = 2131744234;
                }
                tl5Var.a.t(jh6.M0(i, null), false, true);
                tl5Var.invalidate();
                bkbVar.f(true, true);
                bkbVar.d0(true);
                bkbVar.J0.a(false, true);
                bkbVar.K0.b(true, true);
                bkbVar.i0(true, true);
                return;
        }
    }

    public ajb(bjb bjbVar, boolean z, Runnable runnable) {
        this.b = bjbVar;
        this.d = z;
        this.c = runnable;
    }
}
