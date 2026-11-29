package defpackage;
public final class gj7 extends q2 implements Runnable {
    public final Runnable n;

    public gj7(Runnable runnable) {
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
