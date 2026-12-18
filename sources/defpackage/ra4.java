package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class ra4 implements mwb, ce9 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public ra4(Executor executor) {
        this.c = executor;
    }

    public final void a(cq4 cq4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(sa3.class)) {
                this.a.put(sa3.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(sa3.class)).put(cq4Var, executor);
        }
    }
}
