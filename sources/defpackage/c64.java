package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class c64 implements ihb, b39 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public c64(Executor executor) {
        this.c = executor;
    }

    public final void a(tk4 tk4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(d73.class)) {
                this.a.put(d73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(d73.class)).put(tk4Var, executor);
        }
    }
}
