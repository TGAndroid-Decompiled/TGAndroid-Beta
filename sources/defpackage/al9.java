package defpackage;

import java.util.concurrent.ThreadFactory;
public final class al9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new zk9(runnable);
    }
}
