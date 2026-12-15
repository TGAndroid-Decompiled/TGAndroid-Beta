package defpackage;

import org.telegram.messenger.a;
public final class vi6 implements Runnable {
    public final byte a;
    public final lj6 b;
    public final eq5 c;

    public vi6(lj6 lj6Var, eq5 eq5Var, byte b) {
        this.a = b;
        this.b = lj6Var;
        this.c = eq5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                lj6 lj6Var = this.b;
                eq5 eq5Var = this.c;
                if (lj6Var.H != null && lj6Var.getParentActivity() != null) {
                    try {
                        ((mo2) eq5Var).x();
                        ((oef) a.j()).initializeMaps(a.b);
                        ((mo2) lj6Var.H).p(new dx(lj6Var, (byte) 9));
                        lj6Var.x0 = true;
                        if (lj6Var.y0) {
                            ((mo2) lj6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                lj6 lj6Var2 = this.b;
                eq5 eq5Var2 = this.c;
                try {
                    ((mo2) eq5Var2).x();
                } catch (Exception unused) {
                }
                bm.f3(new vi6(lj6Var2, eq5Var2, (byte) 0));
                return;
        }
    }
}
