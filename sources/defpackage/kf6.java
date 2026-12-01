package defpackage;

import org.telegram.messenger.a;
public final class kf6 implements Runnable {
    public final byte a;
    public final ag6 b;
    public final xm5 c;

    public kf6(ag6 ag6Var, xm5 xm5Var, byte b) {
        this.a = b;
        this.b = ag6Var;
        this.c = xm5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ag6 ag6Var = this.b;
                xm5 xm5Var = this.c;
                if (ag6Var.H != null && ag6Var.getParentActivity() != null) {
                    try {
                        ((dn2) xm5Var).t();
                        ((n9f) a.j()).initializeMaps(a.b);
                        ((dn2) ag6Var.H).l(new fw(ag6Var, (byte) 9));
                        ag6Var.x0 = true;
                        if (ag6Var.y0) {
                            ((dn2) ag6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                ag6 ag6Var2 = this.b;
                xm5 xm5Var2 = this.c;
                try {
                    ((dn2) xm5Var2).t();
                } catch (Exception unused) {
                }
                gl.d3(new kf6(ag6Var2, xm5Var2, (byte) 0));
                return;
        }
    }
}
