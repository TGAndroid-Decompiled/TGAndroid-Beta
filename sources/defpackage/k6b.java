package defpackage;
public final class k6b implements Runnable {
    public final byte a;
    public final Runnable b;
    public final Runnable c;

    public k6b(Runnable runnable, Runnable runnable2, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = runnable2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        Runnable runnable2 = this.b;
        switch (b) {
            case 0:
                runnable2.run();
                runnable.run();
                return;
            default:
                rvb.b(runnable2);
                if (runnable != null) {
                    am.f3(runnable);
                    return;
                }
                return;
        }
    }
}
