package defpackage;
public abstract class tji {
    public static s4i a;

    public static synchronized bji a(eii eiiVar) {
        bji bjiVar;
        synchronized (tji.class) {
            s4i s4iVar = a;
            if (s4iVar == null) {
                s4iVar = new s4i((byte) 3);
                a = s4iVar;
            }
            bjiVar = (bji) s4iVar.c(eiiVar);
        }
        return bjiVar;
    }
}
