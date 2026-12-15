package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class mge extends shf {
    public final eza a = new eza((byte) 17);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        eza ezaVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ezaVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) ezaVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new bge(exc));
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
