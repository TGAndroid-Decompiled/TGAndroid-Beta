package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class sb4 implements hyb, rf9 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public sb4(Executor executor) {
        this.c = executor;
    }

    public final void a(ar4 ar4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(ob3.class)) {
                this.a.put(ob3.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(ob3.class)).put(ar4Var, executor);
        }
    }
}
