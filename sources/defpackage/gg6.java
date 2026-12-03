package defpackage;

import org.telegram.messenger.a;
public final class gg6 implements Runnable {
    public final byte a;
    public final wg6 b;
    public final tn5 c;

    public gg6(wg6 wg6Var, tn5 tn5Var, byte b) {
        this.a = b;
        this.b = wg6Var;
        this.c = tn5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wg6 wg6Var = this.b;
                tn5 tn5Var = this.c;
                if (wg6Var.H != null && wg6Var.getParentActivity() != null) {
                    try {
                        ((sn2) tn5Var).w();
                        ((qaf) a.j()).initializeMaps(a.b);
                        ((sn2) wg6Var.H).p(new tw(wg6Var, (byte) 9));
                        wg6Var.x0 = true;
                        if (wg6Var.y0) {
                            ((sn2) wg6Var.H).A();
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
                wg6 wg6Var2 = this.b;
                tn5 tn5Var2 = this.c;
                try {
                    ((sn2) tn5Var2).w();
                } catch (Exception unused) {
                }
                pl.e3(new gg6(wg6Var2, tn5Var2, (byte) 0));
                return;
        }
    }
}
