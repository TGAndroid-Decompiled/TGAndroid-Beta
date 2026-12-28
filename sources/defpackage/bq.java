package defpackage;

import java.lang.ref.WeakReference;
public abstract class bq {
    public static final int a = -100;
    public static final du b = new du(0);
    public static final Object c = new Object();

    public static void b(nq nqVar) {
        synchronized (c) {
            du duVar = b;
            duVar.getClass();
            yt ytVar = new yt(duVar);
            while (ytVar.hasNext()) {
                bq bqVar = (bq) ((WeakReference) ytVar.next()).get();
                if (bqVar == nqVar || bqVar == null) {
                    ytVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
