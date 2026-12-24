package defpackage;
public final class d2a implements Runnable {
    public final byte a;
    public final k2a b;
    public final Runnable c;

    public d2a(k2a k2aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = k2aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        k2a k2aVar = this.b;
        switch (b) {
            case 0:
                if (!k2aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!k2aVar.h) {
                    k2aVar.h = true;
                    k2aVar.e.C();
                    k2aVar.b.removeCallbacks(k2aVar.n);
                    o94 o94Var = k2aVar.f;
                    if (o94Var != null) {
                        o94Var.g1();
                        k2aVar.f = null;
                    }
                    k2aVar.g = null;
                    k2aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
