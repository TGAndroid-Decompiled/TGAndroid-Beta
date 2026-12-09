package defpackage;
public final class h73 implements Runnable {
    public final byte a;
    public final n73 b;

    public h73(n73 n73Var, byte b) {
        this.a = b;
        this.b = n73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                n73Var.a.invalidate();
                return;
            default:
                pu puVar = n73Var.c;
                if (puVar.getParent() != null) {
                    if (n73Var.d) {
                        bm.E2(puVar);
                    } else {
                        try {
                            n73Var.b.removeView(puVar);
                        } catch (Exception unused) {
                        }
                    }
                    o39 o39Var = n73Var.q;
                    if (o39Var != null) {
                        o39Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
