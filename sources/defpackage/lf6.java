package defpackage;

import org.telegram.messenger.a;
public final class lf6 implements Runnable {
    public final byte a;
    public final bg6 b;
    public final ym5 c;

    public lf6(bg6 bg6Var, ym5 ym5Var, byte b) {
        this.a = b;
        this.b = bg6Var;
        this.c = ym5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bg6 bg6Var = this.b;
                ym5 ym5Var = this.c;
                if (bg6Var.H != null && bg6Var.getParentActivity() != null) {
                    try {
                        ((dn2) ym5Var).t();
                        ((q9f) a.j()).initializeMaps(a.b);
                        ((dn2) bg6Var.H).l(new fw(bg6Var, (byte) 9));
                        bg6Var.x0 = true;
                        if (bg6Var.y0) {
                            ((dn2) bg6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                bg6 bg6Var2 = this.b;
                ym5 ym5Var2 = this.c;
                try {
                    ((dn2) ym5Var2).t();
                } catch (Exception unused) {
                }
                gl.d3(new lf6(bg6Var2, ym5Var2, (byte) 0));
                return;
        }
    }
}
