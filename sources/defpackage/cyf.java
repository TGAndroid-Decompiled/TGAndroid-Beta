package defpackage;
public abstract class cyf {
    public static zhf a;

    public static synchronized uxf a(ixf ixfVar) {
        uxf uxfVar;
        synchronized (cyf.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 4);
                a = zhfVar;
            }
            uxfVar = (uxf) zhfVar.c(ixfVar);
        }
        return uxfVar;
    }

    public static synchronized uxf b() {
        uxf a2;
        synchronized (cyf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
