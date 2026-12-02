package defpackage;
public final class n3d implements Runnable {
    public final byte a;
    public final iu b;

    public n3d(iu iuVar, byte b) {
        this.a = b;
        this.b = iuVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iu iuVar = this.b;
        switch (b) {
            case 0:
                boolean z = iuVar.a0;
                vt0 vt0Var = iuVar.c0;
                if (z) {
                    vt0Var.requestFocus();
                    ol.F3(vt0Var);
                    return;
                }
                vt0Var.clearFocus();
                ol.u1(vt0Var);
                return;
            default:
                iuVar.B0 = true;
                if (iuVar.getParent() != null) {
                    iuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    iuVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
