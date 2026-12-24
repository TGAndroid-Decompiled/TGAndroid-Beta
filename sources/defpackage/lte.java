package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class lte extends cvf {
    public final e6b a = new e6b((byte) 18);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        e6b e6bVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) e6bVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) e6bVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new ate(exc));
        if (list == null) {
            return;
        }
        synchronized (list) {
            for (Throwable th : list) {
                System.err.print("Suppressed: ");
                th.printStackTrace();
            }
        }
    }
}
