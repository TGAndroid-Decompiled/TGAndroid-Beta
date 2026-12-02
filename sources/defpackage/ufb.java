package defpackage;
public final class ufb implements Runnable {
    public final byte a = 1;
    public final vfb b;
    public final Runnable c;
    public final boolean d;

    public ufb(vfb vfbVar, Runnable runnable, boolean z) {
        this.b = vfbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        vfb vfbVar = this.b;
        switch (b) {
            case 0:
                vfbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                vgb vgbVar = vfbVar.a;
                gj5 gj5Var = vgbVar.U0;
                if (z) {
                    i = 2131744301;
                } else {
                    i = 2131744302;
                }
                gj5Var.a.t(ue6.M0(i, null), false, true);
                gj5Var.invalidate();
                vgbVar.f(true, true);
                vgbVar.d0(true);
                vgbVar.J0.a(false, true);
                vgbVar.K0.b(true, true);
                vgbVar.i0(true, true);
                return;
        }
    }

    public ufb(vfb vfbVar, boolean z, Runnable runnable) {
        this.b = vfbVar;
        this.d = z;
        this.c = runnable;
    }
}
