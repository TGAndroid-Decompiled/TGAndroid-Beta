package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class cae extends dbf {
    public final gbb a = new gbb((byte) 17);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        gbb gbbVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) gbbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) gbbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new r9e(exc));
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
