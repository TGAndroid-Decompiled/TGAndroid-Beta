package defpackage;
public abstract class tdh {
    public static rah a;

    public static int a(luf lufVar) {
        int i;
        int i2 = 0;
        for (Object obj : lufVar) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 += i;
        }
        return i2;
    }

    public static synchronized zch b(dch dchVar) {
        zch zchVar;
        synchronized (tdh.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 1);
                a = rahVar;
            }
            zchVar = (zch) rahVar.c(dchVar);
        }
        return zchVar;
    }
}
