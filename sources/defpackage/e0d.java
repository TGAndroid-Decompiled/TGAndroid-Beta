package defpackage;
public final class e0d implements Runnable {
    public final byte a;
    public final wu b;

    public e0d(wu wuVar, byte b) {
        this.a = b;
        this.b = wuVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wu wuVar = this.b;
        switch (b) {
            case 0:
                boolean z = wuVar.a0;
                wc wcVar = wuVar.c0;
                if (z) {
                    wcVar.requestFocus();
                    hm.E3(wcVar);
                    return;
                }
                wcVar.clearFocus();
                hm.t1(wcVar);
                return;
            default:
                wuVar.B0 = true;
                if (wuVar.getParent() != null) {
                    wuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    wuVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
