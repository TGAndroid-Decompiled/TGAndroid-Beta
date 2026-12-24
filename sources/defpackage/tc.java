package defpackage;

import java.util.concurrent.Executor;
public final class tc implements Executor {
    public final byte a;

    public tc(byte b) {
        this.a = b;
    }

    @Override
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                bm.g3(runnable);
                return;
            case 1:
                runnable.run();
                return;
            default:
                return;
        }
    }

    private final void a(Runnable runnable) {
    }
}
