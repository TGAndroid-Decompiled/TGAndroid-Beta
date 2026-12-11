package defpackage;
public final class f73 implements Runnable {
    public final byte a;
    public final l73 b;

    public f73(l73 l73Var, byte b) {
        this.a = b;
        this.b = l73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l73 l73Var = this.b;
        switch (b) {
            case 0:
                l73Var.a.invalidate();
                return;
            default:
                f6a f6aVar = l73Var.c;
                if (f6aVar.getParent() != null) {
                    if (l73Var.d) {
                        am.E2(f6aVar);
                    } else {
                        try {
                            l73Var.b.removeView(f6aVar);
                        } catch (Exception unused) {
                        }
                    }
                    b59 b59Var = l73Var.q;
                    if (b59Var != null) {
                        b59Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
