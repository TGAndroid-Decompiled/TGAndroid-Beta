package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class rcg extends ueh {
    public final x5b a = new x5b((byte) 18);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        x5b x5bVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) x5bVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) x5bVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new gcg(exc));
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
