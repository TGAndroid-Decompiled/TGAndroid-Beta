package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class bbe extends dcf {
    public final thb a = new thb((byte) 16);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        thb thbVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) thbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) thbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new qae(exc));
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
