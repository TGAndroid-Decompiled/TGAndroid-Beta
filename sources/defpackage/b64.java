package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class b64 implements ghb, r09 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public b64(Executor executor) {
        this.c = executor;
    }

    public final void a(qj4 qj4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(z73.class)) {
                this.a.put(z73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(z73.class)).put(qj4Var, executor);
        }
    }
}
