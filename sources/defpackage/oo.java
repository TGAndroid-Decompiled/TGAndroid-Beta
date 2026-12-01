package defpackage;

import java.lang.ref.WeakReference;
public abstract class oo {
    public static final int a = -100;
    public static final qs b = new qs(0);
    public static final Object c = new Object();

    public static void b(ap apVar) {
        synchronized (c) {
            qs qsVar = b;
            qsVar.getClass();
            ls lsVar = new ls(qsVar);
            while (lsVar.hasNext()) {
                oo ooVar = (oo) ((WeakReference) lsVar.next()).get();
                if (ooVar == apVar || ooVar == null) {
                    lsVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
