package defpackage;
public final class k0a implements Runnable {
    public final byte a;
    public final r0a b;
    public final Runnable c;

    public k0a(r0a r0aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = r0aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        r0a r0aVar = this.b;
        switch (b) {
            case 0:
                if (!r0aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!r0aVar.h) {
                    r0aVar.h = true;
                    r0aVar.e.C();
                    r0aVar.b.removeCallbacks(r0aVar.n);
                    r94 r94Var = r0aVar.f;
                    if (r94Var != null) {
                        r94Var.g1();
                        r0aVar.f = null;
                    }
                    r0aVar.g = null;
                    r0aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
