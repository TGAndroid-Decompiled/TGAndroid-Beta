package defpackage;

import java.util.concurrent.ThreadFactory;
public final class ps9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new os9(runnable);
    }
}
