package defpackage;
public final class peb implements Runnable {
    public final byte a = 1;
    public final qeb b;
    public final Runnable c;
    public final boolean d;

    public peb(qeb qebVar, Runnable runnable, boolean z) {
        this.b = qebVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qebVar.g(runnable, z);
                return;
            default:
                runnable.run();
                qfb qfbVar = qebVar.a;
                ji5 ji5Var = qfbVar.U0;
                if (z) {
                    i = 2131744306;
                } else {
                    i = 2131744307;
                }
                ji5Var.a.t(xd6.M0(i, null), false, true);
                ji5Var.invalidate();
                qfbVar.f(true, true);
                qfbVar.d0(true);
                qfbVar.J0.a(false, true);
                qfbVar.K0.b(true, true);
                qfbVar.i0(true, true);
                return;
        }
    }

    public peb(qeb qebVar, boolean z, Runnable runnable) {
        this.b = qebVar;
        this.d = z;
        this.c = runnable;
    }
}
