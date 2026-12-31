package defpackage;

import java.util.concurrent.ThreadFactory;
public final class kg9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new jg9(runnable);
    }
}
