package defpackage;
public final class dh9 implements Runnable {
    public final byte a;
    public final hh9 b;

    public dh9(hh9 hh9Var, byte b) {
        this.a = b;
        this.b = hh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hh9 hh9Var = this.b;
        switch (b) {
            case 0:
                if (hh9Var.h == null && hh9Var.d != null && !hh9Var.isFinished && hh9Var.getParentActivity() != null) {
                    hh9Var.o0(hh9Var.d.H0(), 0.0f, true);
                    hh9Var.h.setVisibility(4);
                    k54 k54Var = hh9Var.y;
                    if (k54Var != null) {
                        k54Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                k54 k54Var2 = hh9Var.y;
                if (k54Var2 != null) {
                    k54Var2.invalidate();
                }
                hh9Var.v0();
                return;
            default:
                hh9Var.t0();
                return;
        }
    }
}
