package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class kee extends pff {
    public final sxa a = new sxa((byte) 17);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        sxa sxaVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) sxaVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) sxaVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new zde(exc));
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
