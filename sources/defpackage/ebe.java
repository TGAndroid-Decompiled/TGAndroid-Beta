package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class ebe extends gcf {
    public final whb a = new whb((byte) 16);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        whb whbVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) whbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) whbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new tae(exc));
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
