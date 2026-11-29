package defpackage;
public final class f63 implements Runnable {
    public final byte a;
    public final l63 b;

    public f63(l63 l63Var, byte b) {
        this.a = b;
        this.b = l63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                l63Var.a.invalidate();
                return;
            default:
                su suVar = l63Var.c;
                if (suVar.getParent() != null) {
                    if (l63Var.d) {
                        hm.B2(suVar);
                    } else {
                        try {
                            l63Var.b.removeView(suVar);
                        } catch (Exception unused) {
                        }
                    }
                    aj8 aj8Var = l63Var.q;
                    if (aj8Var != null) {
                        aj8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
