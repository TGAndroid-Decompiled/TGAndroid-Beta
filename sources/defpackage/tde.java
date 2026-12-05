package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class tde extends xef {
    public final wqb b = new wqb((byte) 14);

    @Override
    public final void b(Exception exc) {
        exc.printStackTrace();
        wqb wqbVar = this.b;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) wqbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) wqbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new ide(exc));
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
