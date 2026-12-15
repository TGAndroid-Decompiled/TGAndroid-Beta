package defpackage;
public abstract class quf {
    public static nef a;

    public static synchronized iuf a(wtf wtfVar) {
        iuf iufVar;
        synchronized (quf.class) {
            nef nefVar = a;
            if (nefVar == null) {
                nefVar = new nef((byte) 4);
                a = nefVar;
            }
            iufVar = (iuf) nefVar.c(wtfVar);
        }
        return iufVar;
    }

    public static synchronized iuf b() {
        iuf a2;
        synchronized (quf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
