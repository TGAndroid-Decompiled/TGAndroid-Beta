package defpackage;

import org.telegram.messenger.a;
public final class ig6 implements Runnable {
    public final byte a;
    public final vg6 b;
    public final gn5 c;

    public ig6(vg6 vg6Var, gn5 gn5Var, byte b) {
        this.a = b;
        this.b = vg6Var;
        this.c = gn5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                vg6 vg6Var = this.b;
                gn5 gn5Var = this.c;
                if (vg6Var.K != null && vg6Var.getParentActivity() != null) {
                    try {
                        ((hm2) gn5Var).B();
                        ((wii) a.j()).initializeMaps(a.b);
                        ((hm2) vg6Var.K).t(new lx(vg6Var, (byte) 9));
                        vg6Var.A0 = true;
                        if (vg6Var.B0) {
                            ((hm2) vg6Var.K).G();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                vg6 vg6Var2 = this.b;
                gn5 gn5Var2 = this.c;
                try {
                    ((hm2) gn5Var2).B();
                } catch (Exception unused) {
                }
                pm.h3(new ig6(vg6Var2, gn5Var2, (byte) 0));
                return;
        }
    }
}
