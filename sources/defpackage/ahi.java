package defpackage;
public abstract class ahi {
    public static z0i a;

    public static synchronized sgi a(ggi ggiVar) {
        sgi sgiVar;
        synchronized (ahi.class) {
            z0i z0iVar = a;
            if (z0iVar == null) {
                z0iVar = new z0i((byte) 4);
                a = z0iVar;
            }
            sgiVar = (sgi) z0iVar.c(ggiVar);
        }
        return sgiVar;
    }

    public static synchronized sgi b() {
        sgi a2;
        synchronized (ahi.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
