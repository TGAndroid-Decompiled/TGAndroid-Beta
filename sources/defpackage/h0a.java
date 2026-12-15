package defpackage;
public final class h0a implements Runnable {
    public final byte a;
    public final o0a b;
    public final Runnable c;

    public h0a(o0a o0aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = o0aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        o0a o0aVar = this.b;
        switch (b) {
            case 0:
                if (!o0aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!o0aVar.h) {
                    o0aVar.h = true;
                    o0aVar.e.C();
                    o0aVar.b.removeCallbacks(o0aVar.n);
                    q94 q94Var = o0aVar.f;
                    if (q94Var != null) {
                        q94Var.g1();
                        o0aVar.f = null;
                    }
                    o0aVar.g = null;
                    o0aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
