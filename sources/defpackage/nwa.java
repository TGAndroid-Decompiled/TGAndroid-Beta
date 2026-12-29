package defpackage;
public final class nwa {
    public static final nwa b;
    public final lj2 a = new lj2((byte) 1);

    static {
        nwa nwaVar = new nwa();
        synchronized (nwa.class) {
            b = nwaVar;
        }
    }
}
