package defpackage;
public final class b73 implements Runnable {
    public final byte a;
    public final h73 b;

    public b73(h73 h73Var, byte b) {
        this.a = b;
        this.b = h73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h73 h73Var = this.b;
        switch (b) {
            case 0:
                h73Var.a.invalidate();
                return;
            default:
                ku kuVar = h73Var.c;
                if (kuVar.getParent() != null) {
                    if (h73Var.d) {
                        ul.D2(kuVar);
                    } else {
                        try {
                            h73Var.b.removeView(kuVar);
                        } catch (Exception unused) {
                        }
                    }
                    u79 u79Var = h73Var.q;
                    if (u79Var != null) {
                        u79Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
