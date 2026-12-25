package defpackage;
public final class k8a implements Runnable {
    public final byte a;
    public final s8a b;
    public final Runnable c;

    public k8a(s8a s8aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = s8aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        s8a s8aVar = this.b;
        switch (b) {
            case 0:
                if (!s8aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!s8aVar.h) {
                    s8aVar.h = true;
                    s8aVar.e.C();
                    s8aVar.b.removeCallbacks(s8aVar.n);
                    yd4 yd4Var = s8aVar.f;
                    if (yd4Var != null) {
                        yd4Var.h1();
                        s8aVar.f = null;
                    }
                    s8aVar.g = null;
                    s8aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
