package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class i54 implements dib, s19 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public i54(Executor executor) {
        this.c = executor;
    }

    public final void a(oj4 oj4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(d73.class)) {
                this.a.put(d73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(d73.class)).put(oj4Var, executor);
        }
    }
}
