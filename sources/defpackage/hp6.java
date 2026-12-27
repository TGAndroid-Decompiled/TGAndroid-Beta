package defpackage;

import org.telegram.messenger.a;
public final class hp6 implements Runnable {
    public final byte a;
    public final xp6 b;
    public final zv5 c;

    public hp6(xp6 xp6Var, zv5 zv5Var, byte b) {
        this.a = b;
        this.b = xp6Var;
        this.c = zv5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xp6 xp6Var = this.b;
                zv5 zv5Var = this.c;
                if (xp6Var.K != null && xp6Var.getParentActivity() != null) {
                    try {
                        ((jq2) zv5Var).t();
                        ((yhg) a.j()).initializeMaps(a.b);
                        ((jq2) xp6Var.K).l(new ey(xp6Var, (byte) 9));
                        xp6Var.A0 = true;
                        if (xp6Var.B0) {
                            ((jq2) xp6Var.K).z();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                xp6 xp6Var2 = this.b;
                zv5 zv5Var2 = this.c;
                try {
                    ((jq2) zv5Var2).t();
                } catch (Exception unused) {
                }
                an.h3(new hp6(xp6Var2, zv5Var2, (byte) 0));
                return;
        }
    }
}
