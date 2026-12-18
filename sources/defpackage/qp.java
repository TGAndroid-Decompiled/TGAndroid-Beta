package defpackage;

import java.lang.ref.WeakReference;
public abstract class qp {
    public static final int a = -100;
    public static final tt b = new tt(0);
    public static final Object c = new Object();

    public static void b(cq cqVar) {
        synchronized (c) {
            tt ttVar = b;
            ttVar.getClass();
            ot otVar = new ot(ttVar);
            while (otVar.hasNext()) {
                qp qpVar = (qp) ((WeakReference) otVar.next()).get();
                if (qpVar == cqVar || qpVar == null) {
                    otVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
