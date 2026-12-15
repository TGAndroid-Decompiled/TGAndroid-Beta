package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class qge extends whf {
    public final hza a = new hza((byte) 17);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        hza hzaVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) hzaVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) hzaVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new fge(exc));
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
