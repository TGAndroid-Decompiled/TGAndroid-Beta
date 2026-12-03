package defpackage;
public final class mgb implements Runnable {
    public final byte a = 1;
    public final ngb b;
    public final Runnable c;
    public final boolean d;

    public mgb(ngb ngbVar, Runnable runnable, boolean z) {
        this.b = ngbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                ngbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                nhb nhbVar = ngbVar.a;
                ak5 ak5Var = nhbVar.U0;
                if (z) {
                    i = 2131744300;
                } else {
                    i = 2131744301;
                }
                ak5Var.a.t(of6.M0(i, null), false, true);
                ak5Var.invalidate();
                nhbVar.f(true, true);
                nhbVar.d0(true);
                nhbVar.J0.a(false, true);
                nhbVar.K0.b(true, true);
                nhbVar.i0(true, true);
                return;
        }
    }

    public mgb(ngb ngbVar, boolean z, Runnable runnable) {
        this.b = ngbVar;
        this.d = z;
        this.c = runnable;
    }
}
