package defpackage;
public abstract class rtf {
    public static pef a;

    public static synchronized zsf a(csf csfVar) {
        zsf zsfVar;
        synchronized (rtf.class) {
            pef pefVar = a;
            if (pefVar == null) {
                pefVar = new pef((byte) 3);
                a = pefVar;
            }
            zsfVar = (zsf) pefVar.c(csfVar);
        }
        return zsfVar;
    }
}
