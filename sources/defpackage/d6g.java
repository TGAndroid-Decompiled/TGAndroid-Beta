package defpackage;
public abstract class d6g {
    public static bqf a;

    public static synchronized v5g a(j5g j5gVar) {
        v5g v5gVar;
        synchronized (d6g.class) {
            bqf bqfVar = a;
            if (bqfVar == null) {
                bqfVar = new bqf((byte) 4);
                a = bqfVar;
            }
            v5gVar = (v5g) bqfVar.c(j5gVar);
        }
        return v5gVar;
    }

    public static synchronized v5g b() {
        v5g a2;
        synchronized (d6g.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
