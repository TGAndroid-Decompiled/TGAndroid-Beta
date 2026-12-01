package defpackage;
public abstract class epf {
    public static c9f a;

    public static synchronized wof a(kof kofVar) {
        wof wofVar;
        synchronized (epf.class) {
            c9f c9fVar = a;
            if (c9fVar == null) {
                c9fVar = new c9f((byte) 4);
                a = c9fVar;
            }
            wofVar = (wof) c9fVar.c(kofVar);
        }
        return wofVar;
    }

    public static synchronized wof b() {
        wof a2;
        synchronized (epf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
