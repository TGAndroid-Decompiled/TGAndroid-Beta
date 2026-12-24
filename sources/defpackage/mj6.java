package defpackage;

import org.telegram.messenger.a;
public final class mj6 implements Runnable {
    public final byte a;
    public final ck6 b;
    public final uq5 c;

    public mj6(ck6 ck6Var, uq5 uq5Var, byte b) {
        this.a = b;
        this.b = ck6Var;
        this.c = uq5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ck6 ck6Var = this.b;
                uq5 uq5Var = this.c;
                if (ck6Var.H != null && ck6Var.getParentActivity() != null) {
                    try {
                        ((ko2) uq5Var).w();
                        ((kif) a.j()).initializeMaps(a.b);
                        ((ko2) ck6Var.H).p(new dx(ck6Var, (byte) 9));
                        ck6Var.x0 = true;
                        if (ck6Var.y0) {
                            ((ko2) ck6Var.H).z();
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
                ck6 ck6Var2 = this.b;
                uq5 uq5Var2 = this.c;
                try {
                    ((ko2) uq5Var2).w();
                } catch (Exception unused) {
                }
                bm.g3(new mj6(ck6Var2, uq5Var2, (byte) 0));
                return;
        }
    }
}
