package defpackage;

import java.util.concurrent.ThreadFactory;
public final class vm9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new um9(runnable);
    }
}
