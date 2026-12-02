package defpackage;
public abstract class hpf {
    public static gaf a;

    public static synchronized pof a(snf snfVar) {
        pof pofVar;
        synchronized (hpf.class) {
            gaf gafVar = a;
            if (gafVar == null) {
                gafVar = new gaf((byte) 3);
                a = gafVar;
            }
            pofVar = (pof) gafVar.c(snfVar);
        }
        return pofVar;
    }
}
