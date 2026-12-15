package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class v74 implements hob, h79 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public v74(Executor executor) {
        this.c = executor;
    }

    public final void a(km4 km4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(m93.class)) {
                this.a.put(m93.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(m93.class)).put(km4Var, executor);
        }
    }
}
