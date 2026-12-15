package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;
public interface s2e extends Future {
    void c(Runnable runnable, Executor executor);
}
