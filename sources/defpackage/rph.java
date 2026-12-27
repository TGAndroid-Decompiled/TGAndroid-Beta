package defpackage;
public abstract class rph {
    public static rah a;

    public static synchronized zoh a(coh cohVar) {
        zoh zohVar;
        synchronized (rph.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 3);
                a = rahVar;
            }
            zohVar = (zoh) rahVar.c(cohVar);
        }
        return zohVar;
    }
}
