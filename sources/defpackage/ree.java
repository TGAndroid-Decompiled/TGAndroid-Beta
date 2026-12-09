package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class ree extends xff {
    public final yxa a = new yxa((byte) 17);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        yxa yxaVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) yxaVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) yxaVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new gee(exc));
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
