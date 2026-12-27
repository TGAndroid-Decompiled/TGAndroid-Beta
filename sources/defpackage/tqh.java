package defpackage;
public abstract class tqh {
    public static rah a;

    public static synchronized lqh a(yph yphVar) {
        lqh lqhVar;
        synchronized (tqh.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 4);
                a = rahVar;
            }
            lqhVar = (lqh) rahVar.c(yphVar);
        }
        return lqhVar;
    }

    public static synchronized lqh b() {
        lqh a2;
        synchronized (tqh.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
