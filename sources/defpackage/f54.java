package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class f54 implements wgb, j09 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public f54(Executor executor) {
        this.c = executor;
    }

    public final void a(uj4 uj4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(a73.class)) {
                this.a.put(a73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(a73.class)).put(uj4Var, executor);
        }
    }
}
