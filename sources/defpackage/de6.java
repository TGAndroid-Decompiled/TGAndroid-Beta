package defpackage;

import org.telegram.messenger.a;
public final class de6 implements Runnable {
    public final byte a;
    public final te6 b;
    public final rl5 c;

    public de6(te6 te6Var, rl5 rl5Var, byte b) {
        this.a = b;
        this.b = te6Var;
        this.c = rl5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                te6 te6Var = this.b;
                rl5 rl5Var = this.c;
                if (te6Var.H != null && te6Var.getParentActivity() != null) {
                    try {
                        ((hn2) rl5Var).w();
                        ((i7f) a.j()).initializeMaps(a.b);
                        ((hn2) te6Var.H).n(new gx(te6Var, (byte) 9));
                        te6Var.x0 = true;
                        if (te6Var.y0) {
                            ((hn2) te6Var.H).A();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                te6 te6Var2 = this.b;
                rl5 rl5Var2 = this.c;
                try {
                    ((hn2) rl5Var2).w();
                } catch (Exception unused) {
                }
                hm.c3(new de6(te6Var2, rl5Var2, (byte) 0));
                return;
        }
    }
}
