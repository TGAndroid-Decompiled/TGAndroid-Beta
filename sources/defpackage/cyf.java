package defpackage;
public abstract class cyf {
    public static aif a;

    public static synchronized uxf a(ixf ixfVar) {
        uxf uxfVar;
        synchronized (cyf.class) {
            aif aifVar = a;
            if (aifVar == null) {
                aifVar = new aif((byte) 4);
                a = aifVar;
            }
            uxfVar = (uxf) aifVar.c(ixfVar);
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
