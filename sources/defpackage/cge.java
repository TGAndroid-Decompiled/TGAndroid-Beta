package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class cge extends ihf {
    public final jgc a = new jgc((byte) 15);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        jgc jgcVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) jgcVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) jgcVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new rfe(exc));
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
