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
                m7a m7aVar = z73Var.c;
                if (m7aVar.getParent() != null) {
                    if (z73Var.d) {
                        bm.E2(m7aVar);
                    } else {
                        try {
                            z73Var.b.removeView(m7aVar);
                        } catch (Exception unused) {
                        }
                    }
                    i49 i49Var = z73Var.q;
                    if (i49Var != null) {
                        i49Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
