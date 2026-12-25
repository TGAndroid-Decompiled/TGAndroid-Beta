package defpackage;
public final class ojd implements Runnable {
    public final byte a;
    public final vv b;

    public ojd(vv vvVar, byte b) {
        this.a = b;
        this.b = vvVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vv vvVar = this.b;
        switch (b) {
            case 0:
                boolean z = vvVar.d0;
                ad adVar = vvVar.f0;
                if (z) {
                    adVar.requestFocus();
                    cn.I3(adVar);
                    return;
                }
                adVar.clearFocus();
                cn.x1(adVar);
                return;
            default:
                vvVar.E0 = true;
                if (vvVar.getParent() != null) {
                    vvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    vvVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
