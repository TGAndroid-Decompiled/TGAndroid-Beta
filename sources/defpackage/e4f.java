package defpackage;
public final class e4f implements Runnable {
    public final byte a;
    public final tv b;

    public e4f(tv tvVar, byte b) {
        this.a = b;
        this.b = tvVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tv tvVar = this.b;
        switch (b) {
            case 0:
                boolean z = tvVar.d0;
                ad adVar = tvVar.f0;
                if (z) {
                    adVar.requestFocus();
                    an.J3(adVar);
                    return;
                }
                adVar.clearFocus();
                an.x1(adVar);
                return;
            default:
                tvVar.E0 = true;
                if (tvVar.getParent() != null) {
                    tvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    tvVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
