package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class c84 implements lmb, r69 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public c84(Executor executor) {
        this.c = executor;
    }

    public final void a(fn4 fn4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(r83.class)) {
                this.a.put(r83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(r83.class)).put(fn4Var, executor);
        }
    }
}
