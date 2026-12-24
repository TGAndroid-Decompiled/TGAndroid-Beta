package defpackage;
public final class j6a implements Runnable {
    public final byte a;
    public final m6a b;

    public j6a(m6a m6aVar, byte b) {
        this.a = b;
        this.b = m6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m6a m6aVar = this.b;
        switch (b) {
            case 0:
                m6aVar.c();
                return;
            default:
                m6aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(m93.h).setDuration(280L).start();
                m6aVar.c = System.currentTimeMillis();
                m6aVar.invalidate();
                try {
                    m6aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                cn.h3(m6aVar.h, 59500L);
                return;
        }
    }
}
