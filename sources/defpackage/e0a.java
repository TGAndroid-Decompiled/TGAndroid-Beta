package defpackage;
public final class e0a implements Runnable {
    public final byte a;
    public final l0a b;
    public final Runnable c;

    public e0a(l0a l0aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = l0aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        l0a l0aVar = this.b;
        switch (b) {
            case 0:
                if (!l0aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!l0aVar.h) {
                    l0aVar.h = true;
                    l0aVar.e.C();
                    l0aVar.b.removeCallbacks(l0aVar.n);
                    o94 o94Var = l0aVar.f;
                    if (o94Var != null) {
                        o94Var.g1();
                        l0aVar.f = null;
                    }
                    l0aVar.g = null;
                    l0aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
