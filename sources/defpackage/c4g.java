package defpackage;
public final class c4g extends y2g implements Runnable {
    public final Runnable n;

    public c4g(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return jz6.n("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (y2g.f.f(this, null, new r2g(e))) {
                y2g.g(this);
            }
            throw e;
        }
    }
}
