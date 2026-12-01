package defpackage;
public abstract class hof {
    public static g9f a;

    public static synchronized pnf a(smf smfVar) {
        pnf pnfVar;
        synchronized (hof.class) {
            g9f g9fVar = a;
            if (g9fVar == null) {
                g9fVar = new g9f((byte) 3);
                a = g9fVar;
            }
            pnfVar = (pnf) g9fVar.c(smfVar);
        }
        return pnfVar;
    }
}
