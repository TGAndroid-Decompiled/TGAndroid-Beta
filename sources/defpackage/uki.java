package defpackage;
public abstract class uki {
    public static s4i a;

    public static synchronized mki a(aki akiVar) {
        mki mkiVar;
        synchronized (uki.class) {
            s4i s4iVar = a;
            if (s4iVar == null) {
                s4iVar = new s4i((byte) 4);
                a = s4iVar;
            }
            mkiVar = (mki) s4iVar.c(akiVar);
        }
        return mkiVar;
    }

    public static synchronized mki b() {
        mki a2;
        synchronized (uki.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
