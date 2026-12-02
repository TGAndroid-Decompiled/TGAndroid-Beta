package defpackage;
public abstract class idf {
    public static gaf b;
    public final byte a = 1;

    public static synchronized ocf a(tbf tbfVar) {
        ocf ocfVar;
        synchronized (idf.class) {
            gaf gafVar = b;
            if (gafVar == null) {
                gafVar = new gaf((byte) 1);
                b = gafVar;
            }
            ocfVar = (ocf) gafVar.c(tbfVar);
        }
        return ocfVar;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((xnf) this).c.toString();
            default:
                return super.toString();
        }
    }
}
