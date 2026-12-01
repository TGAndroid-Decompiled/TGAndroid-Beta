package defpackage;
public abstract class hpf {
    public static f9f a;

    public static synchronized zof a(nof nofVar) {
        zof zofVar;
        synchronized (hpf.class) {
            f9f f9fVar = a;
            if (f9fVar == null) {
                f9fVar = new f9f((byte) 4);
                a = f9fVar;
            }
            zofVar = (zof) f9fVar.c(nofVar);
        }
        return zofVar;
    }

    public static synchronized zof b() {
        zof a2;
        synchronized (hpf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
