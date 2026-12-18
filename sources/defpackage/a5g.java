package defpackage;
public abstract class a5g {
    public static xof a;

    public static synchronized s4g a(g4g g4gVar) {
        s4g s4gVar;
        synchronized (a5g.class) {
            xof xofVar = a;
            if (xofVar == null) {
                xofVar = new xof((byte) 4);
                a = xofVar;
            }
            s4gVar = (s4g) xofVar.c(g4gVar);
        }
        return s4gVar;
    }

    public static synchronized s4g b() {
        s4g a2;
        synchronized (a5g.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
