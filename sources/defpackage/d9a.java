package defpackage;
public final class d9a implements Runnable {
    public final byte a;
    public final l9a b;
    public final Runnable c;

    public d9a(l9a l9aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = l9aVar;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                if (!l9aVar.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!l9aVar.h) {
                    l9aVar.h = true;
                    l9aVar.e.C();
                    l9aVar.b.removeCallbacks(l9aVar.n);
                    td4 td4Var = l9aVar.f;
                    if (td4Var != null) {
                        td4Var.h1();
                        l9aVar.f = null;
                    }
                    l9aVar.g = null;
                    l9aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
