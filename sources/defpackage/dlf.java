package defpackage;
public abstract class dlf {
    public static aif a;

    public static synchronized ikf a(njf njfVar) {
        ikf ikfVar;
        synchronized (dlf.class) {
            aif aifVar = a;
            if (aifVar == null) {
                aifVar = new aif((byte) 1);
                a = aifVar;
            }
            ikfVar = (ikf) aifVar.c(njfVar);
        }
        return ikfVar;
    }

    public abstract void b(Exception exc);
}
