package defpackage;
public final class dx9 implements Runnable {
    public final byte a;
    public final ix9 b;

    public dx9(ix9 ix9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                i0a i0aVar = ix9Var.P2;
                if (i0aVar != null && ix9Var.j2 != null) {
                    ix9Var.Q2 = true;
                    i0aVar.b().a.m(false);
                    try {
                        ix9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((uy9) ix9Var.j2).a(ix9Var, ix9Var.P2, true);
                    return;
                }
                return;
            case 1:
                ix9Var.L();
                return;
            default:
                ix9Var.Q();
                return;
        }
    }
}
