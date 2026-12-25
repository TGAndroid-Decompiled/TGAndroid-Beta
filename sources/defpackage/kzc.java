package defpackage;

import java.util.concurrent.Callable;
public final class kzc implements Callable {
    @Override
    public final Object call() {
        return Thread.currentThread();
    }
}
