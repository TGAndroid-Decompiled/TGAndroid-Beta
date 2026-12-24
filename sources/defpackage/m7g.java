package defpackage;
public abstract class m7g {
    public static krf a;

    public static synchronized e7g a(s6g s6gVar) {
        e7g e7gVar;
        synchronized (m7g.class) {
            krf krfVar = a;
            if (krfVar == null) {
                krfVar = new krf((byte) 4);
                a = krfVar;
            }
            e7gVar = (e7g) krfVar.c(s6gVar);
        }
        return e7gVar;
    }

    public static synchronized e7g b() {
        e7g a2;
        synchronized (m7g.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
