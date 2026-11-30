package defpackage;

import org.telegram.messenger.a;
public final class ne6 implements Runnable {
    public final byte a;
    public final df6 b;
    public final am5 c;

    public ne6(df6 df6Var, am5 am5Var, byte b) {
        this.a = b;
        this.b = df6Var;
        this.c = am5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                df6 df6Var = this.b;
                am5 am5Var = this.c;
                if (df6Var.H != null && df6Var.getParentActivity() != null) {
                    try {
                        ((km2) am5Var).w();
                        ((o8f) a.j()).initializeMaps(a.b);
                        ((km2) df6Var.H).n(new gw(df6Var, (byte) 9));
                        df6Var.x0 = true;
                        if (df6Var.y0) {
                            ((km2) df6Var.H).A();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                df6 df6Var2 = this.b;
                am5 am5Var2 = this.c;
                try {
                    ((km2) am5Var2).w();
                } catch (Exception unused) {
                }
                hl.d3(new ne6(df6Var2, am5Var2, (byte) 0));
                return;
        }
    }
}
