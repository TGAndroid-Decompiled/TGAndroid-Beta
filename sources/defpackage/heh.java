package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class heh extends bki {
    public final mqg a;

    public heh() {
        ?? obj = new Object();
        obj.a = new ConcurrentHashMap(16, 0.75f, 10);
        obj.b = new ReferenceQueue();
        this.a = obj;
    }

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        mqg mqgVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) mqgVar.a;
        ReferenceQueue referenceQueue = (ReferenceQueue) mqgVar.b;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new wdh(exc));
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
