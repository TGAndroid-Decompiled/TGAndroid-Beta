package defpackage;
public final class gof extends cnf implements Runnable {
    public final Runnable n;

    public gof(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return en4.x("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (cnf.f.f(this, null, new vmf(e))) {
                cnf.g(this);
            }
            throw e;
        }
    }
}
