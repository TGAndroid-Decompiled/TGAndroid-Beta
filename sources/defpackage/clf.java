package defpackage;
public abstract class clf {
    public static zhf a;

    public static synchronized hkf a(mjf mjfVar) {
        hkf hkfVar;
        synchronized (clf.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 1);
                a = zhfVar;
            }
            hkfVar = (hkf) zhfVar.c(mjfVar);
        }
        return hkfVar;
    }

    public abstract void b(Exception exc);
}
