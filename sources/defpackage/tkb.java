package defpackage;
public final class tkb implements Runnable {
    public final byte a = 1;
    public final ukb b;
    public final Runnable c;
    public final boolean d;

    public tkb(ukb ukbVar, Runnable runnable, boolean z) {
        this.b = ukbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        ukb ukbVar = this.b;
        switch (b) {
            case 0:
                ukbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                ulb ulbVar = ukbVar.a;
                qm5 qm5Var = ulbVar.U0;
                if (z) {
                    i = 2131744217;
                } else {
                    i = 2131744218;
                }
                qm5Var.a.t(hi6.M0(i, null), false, true);
                qm5Var.invalidate();
                ulbVar.f(true, true);
                ulbVar.d0(true);
                ulbVar.J0.a(false, true);
                ulbVar.K0.b(true, true);
                ulbVar.i0(true, true);
                return;
        }
    }

    public tkb(ukb ukbVar, boolean z, Runnable runnable) {
        this.b = ukbVar;
        this.d = z;
        this.c = runnable;
    }
}
