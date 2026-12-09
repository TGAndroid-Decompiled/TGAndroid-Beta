package defpackage;
public final class e6d implements Runnable {
    public final byte a;
    public final tu b;

    public e6d(tu tuVar, byte b) {
        this.a = b;
        this.b = tuVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu tuVar = this.b;
        switch (b) {
            case 0:
                boolean z = tuVar.a0;
                gu0 gu0Var = tuVar.c0;
                if (z) {
                    gu0Var.requestFocus();
                    bm.H3(gu0Var);
                    return;
                }
                gu0Var.clearFocus();
                bm.w1(gu0Var);
                return;
            default:
                tuVar.B0 = true;
                if (tuVar.getParent() != null) {
                    tuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    tuVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
