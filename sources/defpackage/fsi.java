package defpackage;
public abstract class fsi {
    public static gci a;

    public static synchronized xri a(lri lriVar) {
        xri xriVar;
        synchronized (fsi.class) {
            gci gciVar = a;
            if (gciVar == null) {
                gciVar = new gci((byte) 4);
                a = gciVar;
            }
            xriVar = (xri) gciVar.c(lriVar);
        }
        return xriVar;
    }

    public static synchronized xri b() {
        xri a2;
        synchronized (fsi.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
