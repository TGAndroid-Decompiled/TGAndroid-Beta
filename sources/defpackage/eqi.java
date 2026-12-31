package defpackage;
public final class eqi extends api implements Runnable {
    public final Runnable n;

    public eqi(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return zo6.o("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (api.f.f(this, null, new toi(e))) {
                api.g(this);
            }
            throw e;
        }
    }
}
