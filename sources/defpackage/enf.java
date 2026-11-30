package defpackage;
public abstract class enf {
    public static d8f a;

    public static synchronized mmf a(plf plfVar) {
        mmf mmfVar;
        synchronized (enf.class) {
            d8f d8fVar = a;
            if (d8fVar == null) {
                d8fVar = new d8f((byte) 3);
                a = d8fVar;
            }
            mmfVar = (mmf) d8fVar.c(plfVar);
        }
        return mmfVar;
    }
}
