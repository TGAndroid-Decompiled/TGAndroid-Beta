package defpackage;
public abstract class nuf {
    public static krf a;

    public static synchronized ttf a(xsf xsfVar) {
        ttf ttfVar;
        synchronized (nuf.class) {
            krf krfVar = a;
            if (krfVar == null) {
                krfVar = new krf((byte) 1);
                a = krfVar;
            }
            ttfVar = (ttf) krfVar.c(xsfVar);
        }
        return ttfVar;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }
}
