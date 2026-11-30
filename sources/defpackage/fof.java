package defpackage;
public abstract class fof {
    public static d8f a;

    public static synchronized xnf a(lnf lnfVar) {
        xnf xnfVar;
        synchronized (fof.class) {
            d8f d8fVar = a;
            if (d8fVar == null) {
                d8fVar = new d8f((byte) 4);
                a = d8fVar;
            }
            xnfVar = (xnf) d8fVar.c(lnfVar);
        }
        return xnfVar;
    }

    public static synchronized xnf b() {
        xnf a2;
        synchronized (fof.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
