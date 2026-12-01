package defpackage;
public abstract class dof {
    public static c9f a;

    public static synchronized lnf a(omf omfVar) {
        lnf lnfVar;
        synchronized (dof.class) {
            c9f c9fVar = a;
            if (c9fVar == null) {
                c9fVar = new c9f((byte) 3);
                a = c9fVar;
            }
            lnfVar = (lnf) c9fVar.c(omfVar);
        }
        return lnfVar;
    }
}
