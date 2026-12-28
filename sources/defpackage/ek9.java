package defpackage;

import java.util.concurrent.ThreadFactory;
public final class ek9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new dk9(runnable);
    }
}
