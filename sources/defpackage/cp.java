package defpackage;

import java.lang.ref.WeakReference;
public abstract class cp {
    public static final int a = -100;
    public static final et b = new et(0);
    public static final Object c = new Object();

    public static void b(op opVar) {
        synchronized (c) {
            et etVar = b;
            etVar.getClass();
            zs zsVar = new zs(etVar);
            while (zsVar.hasNext()) {
                cp cpVar = (cp) ((WeakReference) zsVar.next()).get();
                if (cpVar == opVar || cpVar == null) {
                    zsVar.remove();
                }
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
