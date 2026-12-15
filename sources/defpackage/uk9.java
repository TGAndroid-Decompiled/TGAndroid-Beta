package defpackage;

import java.util.concurrent.ThreadFactory;
public final class uk9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new tk9(runnable);
    }
}
