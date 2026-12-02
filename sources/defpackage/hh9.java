package defpackage;

import java.util.concurrent.ThreadFactory;
public final class hh9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new gh9(runnable);
    }
}
