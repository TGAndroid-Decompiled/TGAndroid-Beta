package defpackage;
public final class fjb implements Runnable {
    public final byte a = 1;
    public final gjb b;
    public final Runnable c;
    public final boolean d;

    public fjb(gjb gjbVar, Runnable runnable, boolean z) {
        this.b = gjbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        gjb gjbVar = this.b;
        switch (b) {
            case 0:
                gjbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                gkb gkbVar = gjbVar.a;
                ul5 ul5Var = gkbVar.U0;
                if (z) {
                    i = 2131744247;
                } else {
                    i = 2131744248;
                }
                ul5Var.a.t(kh6.M0(i, null), false, true);
                ul5Var.invalidate();
                gkbVar.f(true, true);
                gkbVar.d0(true);
                gkbVar.J0.a(false, true);
                gkbVar.K0.b(true, true);
                gkbVar.i0(true, true);
                return;
        }
    }

    public fjb(gjb gjbVar, boolean z, Runnable runnable) {
        this.b = gjbVar;
        this.d = z;
        this.c = runnable;
    }
}
