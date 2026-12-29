package defpackage;
public final class lyf implements Runnable {
    public final byte a;
    public final fv b;

    public lyf(fv fvVar, byte b) {
        this.a = b;
        this.b = fvVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fv fvVar = this.b;
        switch (b) {
            case 0:
                boolean z = fvVar.d0;
                wc wcVar = fvVar.f0;
                if (z) {
                    wcVar.requestFocus();
                    nm.J3(wcVar);
                    return;
                }
                wcVar.clearFocus();
                nm.x1(wcVar);
                return;
            default:
                fvVar.E0 = true;
                if (fvVar.getParent() != null) {
                    fvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    fvVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
