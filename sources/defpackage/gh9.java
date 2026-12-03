package defpackage;

import java.util.concurrent.ThreadFactory;
public final class gh9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new fh9(runnable);
    }
}
