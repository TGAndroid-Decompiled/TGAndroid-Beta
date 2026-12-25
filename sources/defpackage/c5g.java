package defpackage;
public abstract class c5g {
    public static bqf a;

    public static synchronized k4g a(n3g n3gVar) {
        k4g k4gVar;
        synchronized (c5g.class) {
            bqf bqfVar = a;
            if (bqfVar == null) {
                bqfVar = new bqf((byte) 3);
                a = bqfVar;
            }
            k4gVar = (k4g) bqfVar.c(n3gVar);
        }
        return k4gVar;
    }
}
