package defpackage;
public abstract class hqf {
    public static faf a;

    public static synchronized zpf a(npf npfVar) {
        zpf zpfVar;
        synchronized (hqf.class) {
            faf fafVar = a;
            if (fafVar == null) {
                fafVar = new faf((byte) 4);
                a = fafVar;
            }
            zpfVar = (zpf) fafVar.c(npfVar);
        }
        return zpfVar;
    }

    public static synchronized zpf b() {
        zpf a2;
        synchronized (hqf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
