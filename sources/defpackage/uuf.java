package defpackage;
public abstract class uuf {
    public static ref a;

    public static synchronized muf a(auf aufVar) {
        muf mufVar;
        synchronized (uuf.class) {
            ref refVar = a;
            if (refVar == null) {
                refVar = new ref((byte) 4);
                a = refVar;
            }
            mufVar = (muf) refVar.c(aufVar);
        }
        return mufVar;
    }

    public static synchronized muf b() {
        muf a2;
        synchronized (uuf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
