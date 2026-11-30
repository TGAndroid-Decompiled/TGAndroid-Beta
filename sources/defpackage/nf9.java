package defpackage;

import java.util.concurrent.ThreadFactory;
public final class nf9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new mf9(runnable);
    }
}
