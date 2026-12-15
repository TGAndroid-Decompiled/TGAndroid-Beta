package defpackage;
public final class t73 implements Runnable {
    public final byte a;
    public final z73 b;

    public t73(z73 z73Var, byte b) {
        this.a = b;
        this.b = z73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z73 z73Var = this.b;
        switch (b) {
            case 0:
                z73Var.a.invalidate();
                return;
            default:
                n7a n7aVar = z73Var.c;
                if (n7aVar.getParent() != null) {
                    if (z73Var.d) {
                        bm.E2(n7aVar);
                    } else {
                        try {
                            z73Var.b.removeView(n7aVar);
                        } catch (Exception unused) {
                        }
                    }
                    j49 j49Var = z73Var.q;
                    if (j49Var != null) {
                        j49Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
