package defpackage;

import java.util.concurrent.ThreadFactory;
public final class it9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new ht9(runnable);
    }
}
