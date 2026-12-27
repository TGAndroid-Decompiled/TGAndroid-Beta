package defpackage;
public final class a6a implements Runnable {
    public final byte a;
    public final d6a b;

    public a6a(d6a d6aVar, byte b) {
        this.a = b;
        this.b = d6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d6a d6aVar = this.b;
        switch (b) {
            case 0:
                d6aVar.c();
                return;
            default:
                d6aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(d93.h).setDuration(280L).start();
                d6aVar.c = System.currentTimeMillis();
                d6aVar.invalidate();
                try {
                    d6aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                an.i3(d6aVar.h, 59500L);
                return;
        }
    }
}
