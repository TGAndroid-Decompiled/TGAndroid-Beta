package defpackage;
public abstract class suf {
    public static pef a;

    public static synchronized kuf a(ytf ytfVar) {
        kuf kufVar;
        synchronized (suf.class) {
            pef pefVar = a;
            if (pefVar == null) {
                pefVar = new pef((byte) 4);
                a = pefVar;
            }
            kufVar = (kuf) pefVar.c(ytfVar);
        }
        return kufVar;
    }

    public static synchronized kuf b() {
        kuf a2;
        synchronized (suf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
