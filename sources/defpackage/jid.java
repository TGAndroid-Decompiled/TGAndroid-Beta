package defpackage;
public final class jid implements Runnable {
    public final byte a;
    public final vu b;

    public jid(vu vuVar, byte b) {
        this.a = b;
        this.b = vuVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vu vuVar = this.b;
        switch (b) {
            case 0:
                boolean z = vuVar.d0;
                uu0 uu0Var = vuVar.f0;
                if (z) {
                    uu0Var.requestFocus();
                    cm.H3(uu0Var);
                    return;
                }
                uu0Var.clearFocus();
                cm.w1(uu0Var);
                return;
            default:
                vuVar.E0 = true;
                if (vuVar.getParent() != null) {
                    vuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    vuVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
