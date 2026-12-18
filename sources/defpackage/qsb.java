package defpackage;
public final class qsb implements Runnable {
    public final byte a = 1;
    public final rsb b;
    public final Runnable c;
    public final boolean d;

    public qsb(rsb rsbVar, Runnable runnable, boolean z) {
        this.b = rsbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        rsb rsbVar = this.b;
        switch (b) {
            case 0:
                rsbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                qtb qtbVar = rsbVar.a;
                lr5 lr5Var = qtbVar.X0;
                if (z) {
                    i = 2131744181;
                } else {
                    i = 2131744182;
                }
                lr5Var.a.t(on6.M0(i, null), false, true);
                lr5Var.invalidate();
                qtbVar.f(true, true);
                qtbVar.d0(true);
                qtbVar.M0.a(false, true);
                qtbVar.N0.b(true, true);
                qtbVar.i0(true, true);
                return;
        }
    }

    public qsb(rsb rsbVar, boolean z, Runnable runnable) {
        this.b = rsbVar;
        this.d = z;
        this.c = runnable;
    }
}
