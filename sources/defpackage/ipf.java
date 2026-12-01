package defpackage;
public abstract class ipf {
    public static g9f a;

    public static synchronized apf a(oof oofVar) {
        apf apfVar;
        synchronized (ipf.class) {
            g9f g9fVar = a;
            if (g9fVar == null) {
                g9fVar = new g9f((byte) 4);
                a = g9fVar;
            }
            apfVar = (apf) g9fVar.c(oofVar);
        }
        return apfVar;
    }

    public static synchronized apf b() {
        apf a2;
        synchronized (ipf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
