package defpackage;
public abstract class iqf {
    public static gaf a;

    public static synchronized aqf a(opf opfVar) {
        aqf aqfVar;
        synchronized (iqf.class) {
            gaf gafVar = a;
            if (gafVar == null) {
                gafVar = new gaf((byte) 4);
                a = gafVar;
            }
            aqfVar = (aqf) gafVar.c(opfVar);
        }
        return aqfVar;
    }

    public static synchronized aqf b() {
        aqf a2;
        synchronized (iqf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
