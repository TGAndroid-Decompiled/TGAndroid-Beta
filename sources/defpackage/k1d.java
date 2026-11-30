package defpackage;
public final class k1d implements Runnable {
    public final byte a;
    public final wt b;

    public k1d(wt wtVar, byte b) {
        this.a = b;
        this.b = wtVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wt wtVar = this.b;
        switch (b) {
            case 0:
                boolean z = wtVar.a0;
                xs0 xs0Var = wtVar.c0;
                if (z) {
                    xs0Var.requestFocus();
                    hl.F3(xs0Var);
                    return;
                }
                xs0Var.clearFocus();
                hl.u1(xs0Var);
                return;
            default:
                wtVar.B0 = true;
                if (wtVar.getParent() != null) {
                    wtVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    wtVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
