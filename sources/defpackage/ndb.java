package defpackage;
public final class ndb implements Runnable {
    public final byte a = 1;
    public final odb b;
    public final Runnable c;
    public final boolean d;

    public ndb(odb odbVar, Runnable runnable, boolean z) {
        this.b = odbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        odb odbVar = this.b;
        switch (b) {
            case 0:
                odbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                neb nebVar = odbVar.a;
                sj5 sj5Var = nebVar.X0;
                if (z) {
                    i = 2131744074;
                } else {
                    i = 2131744075;
                }
                sj5Var.a.t(rf6.M0(i, null), false, true);
                sj5Var.invalidate();
                nebVar.f(true, true);
                nebVar.d0(true);
                nebVar.M0.a(false, true);
                nebVar.N0.b(true, true);
                nebVar.i0(true, true);
                return;
        }
    }

    public ndb(odb odbVar, boolean z, Runnable runnable) {
        this.b = odbVar;
        this.d = z;
        this.c = runnable;
    }
}
