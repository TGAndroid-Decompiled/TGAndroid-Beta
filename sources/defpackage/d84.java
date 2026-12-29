package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class d84 implements tob, k89 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public d84(Executor executor) {
        this.c = executor;
    }

    public final void a(gn4 gn4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(s83.class)) {
                this.a.put(s83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(s83.class)).put(gn4Var, executor);
        }
    }
}
