package defpackage;
public final class i0a implements Runnable {
    public final byte a;
    public final p0a b;
    public final Runnable c;

    public i0a(p0a p0aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                if (!p0aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!p0aVar.h) {
                    p0aVar.h = true;
                    p0aVar.e.C();
                    p0aVar.b.removeCallbacks(p0aVar.n);
                    r94 r94Var = p0aVar.f;
                    if (r94Var != null) {
                        r94Var.g1();
                        p0aVar.f = null;
                    }
                    p0aVar.g = null;
                    p0aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
