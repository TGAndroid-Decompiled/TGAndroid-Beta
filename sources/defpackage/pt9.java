package defpackage;

import java.util.concurrent.ThreadFactory;
public final class pt9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new ot9(runnable);
    }
}
