package defpackage;
public abstract class csf {
    public static acf a;

    public static synchronized urf a(irf irfVar) {
        urf urfVar;
        synchronized (csf.class) {
            acf acfVar = a;
            if (acfVar == null) {
                acfVar = new acf((byte) 4);
                a = acfVar;
            }
            urfVar = (urf) acfVar.c(irfVar);
        }
        return urfVar;
    }

    public static synchronized urf b() {
        urf a2;
        synchronized (csf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
