package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class dce extends gdf {
    public final ipb a = new ipb((byte) 14);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        ipb ipbVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ipbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) ipbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new sbe(exc));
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
