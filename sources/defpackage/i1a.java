package defpackage;
public final class i1a implements Runnable {
    public final byte a;
    public final p1a b;
    public final Runnable c;

    public i1a(p1a p1aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = p1aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        p1a p1aVar = this.b;
        switch (b) {
            case 0:
                if (!p1aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!p1aVar.h) {
                    p1aVar.h = true;
                    p1aVar.e.C();
                    p1aVar.b.removeCallbacks(p1aVar.n);
                    fa4 fa4Var = p1aVar.f;
                    if (fa4Var != null) {
                        fa4Var.h1();
                        p1aVar.f = null;
                    }
                    p1aVar.g = null;
                    p1aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
