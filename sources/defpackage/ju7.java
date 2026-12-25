package defpackage;
public final class ju7 extends p2 implements Runnable {
    public final Runnable n;

    public ju7(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String j() {
        return "task=[" + this.n + "]";
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Throwable th) {
            m(th);
            throw th;
        }
    }
}
