package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;
public interface qfe extends Future {
    void c(Runnable runnable, Executor executor);
}
