package defpackage;
public final class u4a implements Runnable {
    public final byte a;
    public final x4a b;

    public u4a(x4a x4aVar, byte b) {
        this.a = b;
        this.b = x4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x4a x4aVar = this.b;
        switch (b) {
            case 0:
                x4aVar.c();
                return;
            default:
                x4aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(i83.h).setDuration(280L).start();
                x4aVar.c = System.currentTimeMillis();
                x4aVar.invalidate();
                try {
                    x4aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                cm.g3(x4aVar.h, 59500L);
                return;
        }
    }
}
