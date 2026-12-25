package defpackage;
public final class i5a implements Runnable {
    public final byte a;
    public final l5a b;

    public i5a(l5a l5aVar, byte b) {
        this.a = b;
        this.b = l5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.c();
                return;
            default:
                l5aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(k93.h).setDuration(280L).start();
                l5aVar.c = System.currentTimeMillis();
                l5aVar.invalidate();
                try {
                    l5aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                cn.h3(l5aVar.h, 59500L);
                return;
        }
    }
}
