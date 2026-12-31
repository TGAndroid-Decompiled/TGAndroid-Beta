package defpackage;
public final class d6g implements Runnable {
    public final byte a;
    public final gv b;

    public d6g(gv gvVar, byte b) {
        this.a = b;
        this.b = gvVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gv gvVar = this.b;
        switch (b) {
            case 0:
                boolean z = gvVar.d0;
                yc ycVar = gvVar.f0;
                if (z) {
                    ycVar.requestFocus();
                    pm.J3(ycVar);
                    return;
                }
                ycVar.clearFocus();
                pm.x1(ycVar);
                return;
            default:
                gvVar.E0 = true;
                if (gvVar.getParent() != null) {
                    gvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    gvVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
