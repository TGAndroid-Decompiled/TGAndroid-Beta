package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class fbe extends hcf {
    public final xhb a = new xhb((byte) 16);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        xhb xhbVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) xhbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) xhbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new uae(exc));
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
