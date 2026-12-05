package defpackage;

import java.util.concurrent.ThreadFactory;
public final class ni9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new mi9(runnable);
    }
}
