package defpackage;
public final class tfb implements Runnable {
    public final byte a = 1;
    public final ufb b;
    public final Runnable c;
    public final boolean d;

    public tfb(ufb ufbVar, Runnable runnable, boolean z) {
        this.b = ufbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                ufbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                ugb ugbVar = ufbVar.a;
                hj5 hj5Var = ugbVar.U0;
                if (z) {
                    i = 2131744306;
                } else {
                    i = 2131744307;
                }
                hj5Var.a.t(ve6.M0(i, null), false, true);
                hj5Var.invalidate();
                ugbVar.f(true, true);
                ugbVar.d0(true);
                ugbVar.J0.a(false, true);
                ugbVar.K0.b(true, true);
                ugbVar.i0(true, true);
                return;
        }
    }

    public tfb(ufb ufbVar, boolean z, Runnable runnable) {
        this.b = ufbVar;
        this.d = z;
        this.c = runnable;
    }
}
