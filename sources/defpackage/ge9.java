package defpackage;

import java.util.concurrent.ThreadFactory;
public final class ge9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new fe9(runnable);
    }
}
