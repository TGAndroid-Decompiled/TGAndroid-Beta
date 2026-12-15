package defpackage;
public final class a8b implements Runnable {
    public final byte a;
    public final Runnable b;
    public final Runnable c;

    public a8b(Runnable runnable, Runnable runnable2, byte b) {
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
                nxb.b(runnable2);
                if (runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
        }
    }
}
