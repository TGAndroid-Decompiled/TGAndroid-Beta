package defpackage;
public final class pk7 extends n2 implements Runnable {
    public final Runnable n;

    public pk7(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String l() {
        return "task=[" + this.n + "]";
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Throwable th) {
            n(th);
            throw th;
        }
    }
}
