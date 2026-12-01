package defpackage;

import java.util.concurrent.ThreadFactory;
public final class rg9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new qg9(runnable);
    }
}
