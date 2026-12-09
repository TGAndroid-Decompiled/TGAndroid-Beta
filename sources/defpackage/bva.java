package defpackage;
public final class bva {
    public static final bva b;
    public final rn4 a = new rn4();

    static {
        bva bvaVar = new bva();
        synchronized (bva.class) {
            b = bvaVar;
        }
    }
}
