package defpackage;
public final class roh extends nnh implements Runnable {
    public final Runnable n;

    public roh(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return qz6.n("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (nnh.f.f(this, null, new gnh(e))) {
                nnh.g(this);
            }
            throw e;
        }
    }
}
