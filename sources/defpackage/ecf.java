package defpackage;
public abstract class ecf {
    public static c9f b;
    public final byte a = 1;

    public static synchronized kbf a(paf pafVar) {
        kbf kbfVar;
        synchronized (ecf.class) {
            c9f c9fVar = b;
            if (c9fVar == null) {
                c9fVar = new c9f((byte) 1);
                b = c9fVar;
            }
            kbfVar = (kbf) c9fVar.c(pafVar);
        }
        return kbfVar;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((tmf) this).c.toString();
            default:
                return super.toString();
        }
    }
}
