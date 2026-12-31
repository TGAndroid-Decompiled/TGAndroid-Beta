package defpackage;
public abstract class eri {
    public static gci a;

    public static synchronized mqi a(ppi ppiVar) {
        mqi mqiVar;
        synchronized (eri.class) {
            gci gciVar = a;
            if (gciVar == null) {
                gciVar = new gci((byte) 3);
                a = gciVar;
            }
            mqiVar = (mqi) gciVar.c(ppiVar);
        }
        return mqiVar;
    }
}
