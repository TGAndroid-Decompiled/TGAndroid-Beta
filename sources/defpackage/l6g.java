package defpackage;
public abstract class l6g {
    public static krf a;

    public static synchronized t5g a(w4g w4gVar) {
        t5g t5gVar;
        synchronized (l6g.class) {
            krf krfVar = a;
            if (krfVar == null) {
                krfVar = new krf((byte) 3);
                a = krfVar;
            }
            t5gVar = (t5g) krfVar.c(w4gVar);
        }
        return t5gVar;
    }
}
