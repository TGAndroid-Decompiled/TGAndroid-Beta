package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class ece extends hdf {
    public final jpb a = new jpb((byte) 14);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        jpb jpbVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) jpbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) jpbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new tbe(exc));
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
