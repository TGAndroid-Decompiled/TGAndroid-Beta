package defpackage;

import java.util.concurrent.ThreadFactory;
public final class tj9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new sj9(runnable);
    }
}
