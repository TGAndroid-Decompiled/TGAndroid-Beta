package defpackage;

import org.telegram.messenger.a;
public final class eg6 implements Runnable {
    public final byte a;
    public final ug6 b;
    public final rn5 c;

    public eg6(ug6 ug6Var, rn5 rn5Var, byte b) {
        this.a = b;
        this.b = ug6Var;
        this.c = rn5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ug6 ug6Var = this.b;
                rn5 rn5Var = this.c;
                if (ug6Var.H != null && ug6Var.getParentActivity() != null) {
                    try {
                        ((rn2) rn5Var).w();
                        ((qaf) a.j()).initializeMaps(a.b);
                        ((rn2) ug6Var.H).p(new sw(ug6Var, (byte) 9));
                        ug6Var.x0 = true;
                        if (ug6Var.y0) {
                            ((rn2) ug6Var.H).A();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                ug6 ug6Var2 = this.b;
                rn5 rn5Var2 = this.c;
                try {
                    ((rn2) rn5Var2).w();
                } catch (Exception unused) {
                }
                ol.d3(new eg6(ug6Var2, rn5Var2, (byte) 0));
                return;
        }
    }
}
