package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class cse extends utf {
    public final f5b a = new f5b((byte) 18);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        f5b f5bVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f5bVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) f5bVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new rre(exc));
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
