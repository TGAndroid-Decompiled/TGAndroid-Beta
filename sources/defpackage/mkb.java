package defpackage;
public final class mkb implements Runnable {
    public final byte a = 1;
    public final nkb b;
    public final Runnable c;
    public final boolean d;

    public mkb(nkb nkbVar, Runnable runnable, boolean z) {
        this.b = nkbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        nkb nkbVar = this.b;
        switch (b) {
            case 0:
                nkbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                nlb nlbVar = nkbVar.a;
                om5 om5Var = nlbVar.U0;
                if (z) {
                    i = 2131744217;
                } else {
                    i = 2131744218;
                }
                om5Var.a.t(fi6.M0(i, null), false, true);
                om5Var.invalidate();
                nlbVar.f(true, true);
                nlbVar.d0(true);
                nlbVar.J0.a(false, true);
                nlbVar.K0.b(true, true);
                nlbVar.i0(true, true);
                return;
        }
    }

    public mkb(nkb nkbVar, boolean z, Runnable runnable) {
        this.b = nkbVar;
        this.d = z;
        this.c = runnable;
    }
}
