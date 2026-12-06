package defpackage;
public abstract class dff {
    public static acf a;

    public static synchronized ief a(ndf ndfVar) {
        ief iefVar;
        synchronized (dff.class) {
            acf acfVar = a;
            if (acfVar == null) {
                acfVar = new acf((byte) 1);
                a = acfVar;
            }
            iefVar = (ief) acfVar.c(ndfVar);
        }
        return iefVar;
    }

    public abstract void b(Exception exc);
}
