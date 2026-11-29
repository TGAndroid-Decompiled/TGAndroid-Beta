package defpackage;

import java.util.concurrent.ThreadFactory;
public final class qe9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new pe9(runnable);
    }
}
