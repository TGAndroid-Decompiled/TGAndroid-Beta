package defpackage;

import java.util.concurrent.ThreadFactory;
public final class og9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new ng9(runnable);
    }
}
