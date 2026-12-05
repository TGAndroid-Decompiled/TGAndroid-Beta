package defpackage;
public final class c5d implements Runnable {
    public final byte a;
    public final ju b;

    public c5d(ju juVar, byte b) {
        this.a = b;
        this.b = juVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ju juVar = this.b;
        switch (b) {
            case 0:
                boolean z = juVar.a0;
                wt0 wt0Var = juVar.c0;
                if (z) {
                    wt0Var.requestFocus();
                    pl.G3(wt0Var);
                    return;
                }
                wt0Var.clearFocus();
                pl.v1(wt0Var);
                return;
            default:
                juVar.B0 = true;
                if (juVar.getParent() != null) {
                    juVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    juVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
