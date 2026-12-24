package defpackage;
public final class aa3 implements Runnable {
    public final byte a;
    public final ga3 b;

    public aa3(ga3 ga3Var, byte b) {
        this.a = b;
        this.b = ga3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ga3 ga3Var = this.b;
        switch (b) {
            case 0:
                ga3Var.a.invalidate();
                return;
            default:
                wga wgaVar = ga3Var.c;
                if (wgaVar.getParent() != null) {
                    if (ga3Var.d) {
                        cn.F2(wgaVar);
                    } else {
                        try {
                            ga3Var.b.removeView(wgaVar);
                        } catch (Exception unused) {
                        }
                    }
                    h99 h99Var = ga3Var.q;
                    if (h99Var != null) {
                        h99Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
