package defpackage;
public final class k9a implements Runnable {
    public final byte a;
    public final s9a b;
    public final Runnable c;

    public k9a(s9a s9aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = s9aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        s9a s9aVar = this.b;
        switch (b) {
            case 0:
                if (!s9aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!s9aVar.h) {
                    s9aVar.h = true;
                    s9aVar.e.C();
                    s9aVar.b.removeCallbacks(s9aVar.n);
                    ae4 ae4Var = s9aVar.f;
                    if (ae4Var != null) {
                        ae4Var.h1();
                        s9aVar.f = null;
                    }
                    s9aVar.g = null;
                    s9aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
