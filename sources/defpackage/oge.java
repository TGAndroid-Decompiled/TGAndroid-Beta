package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
public final class oge extends uhf {
    public final fza a = new fza((byte) 17);

    @Override
    public final void a(Exception exc) {
        exc.printStackTrace();
        fza fzaVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fzaVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) fzaVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new dge(exc));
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
