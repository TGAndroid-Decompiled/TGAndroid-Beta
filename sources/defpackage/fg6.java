package defpackage;

import org.telegram.messenger.a;
public final class fg6 implements Runnable {
    public final byte a;
    public final vg6 b;
    public final sn5 c;

    public fg6(vg6 vg6Var, sn5 sn5Var, byte b) {
        this.a = b;
        this.b = vg6Var;
        this.c = sn5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                vg6 vg6Var = this.b;
                sn5 sn5Var = this.c;
                if (vg6Var.H != null && vg6Var.getParentActivity() != null) {
                    try {
                        ((rn2) sn5Var).w();
                        ((raf) a.j()).initializeMaps(a.b);
                        ((rn2) vg6Var.H).p(new sw(vg6Var, (byte) 9));
                        vg6Var.x0 = true;
                        if (vg6Var.y0) {
                            ((rn2) vg6Var.H).A();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                vg6 vg6Var2 = this.b;
                sn5 sn5Var2 = this.c;
                try {
                    ((rn2) sn5Var2).w();
                } catch (Exception unused) {
                }
                ol.d3(new fg6(vg6Var2, sn5Var2, (byte) 0));
                return;
        }
    }
}
