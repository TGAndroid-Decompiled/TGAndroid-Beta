package defpackage;
public abstract class guf {
    public static def a;

    public static synchronized ytf a(mtf mtfVar) {
        ytf ytfVar;
        synchronized (guf.class) {
            def defVar = a;
            if (defVar == null) {
                defVar = new def((byte) 4);
                a = defVar;
            }
            ytfVar = (ytf) defVar.c(mtfVar);
        }
        return ytfVar;
    }

    public static synchronized ytf b() {
        ytf a2;
        synchronized (guf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
