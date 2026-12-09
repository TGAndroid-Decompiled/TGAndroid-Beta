package defpackage;

import java.util.concurrent.ThreadFactory;
public final class ck9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new bk9(runnable);
    }
}
