package defpackage;

import java.lang.ref.WeakReference;
public abstract class qq {
    public static final int a = -100;
    public static final tu b = new tu(0);
    public static final Object c = new Object();

    public static void b(cr crVar) {
        synchronized (c) {
            tu tuVar = b;
            tuVar.getClass();
            ou ouVar = new ou(tuVar);
            while (ouVar.hasNext()) {
                qq qqVar = (qq) ((WeakReference) ouVar.next()).get();
                if (qqVar == crVar || qqVar == null) {
                    ouVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
