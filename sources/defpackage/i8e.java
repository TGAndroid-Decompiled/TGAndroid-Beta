package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class i8e extends k9f {
    public final z9b a = new z9b((byte) 17);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        z9b z9bVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) z9bVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) z9bVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new x7e(exc));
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
