package defpackage;
public final class bpa {
    public static final bpa b;
    public final fl4 a = new fl4((byte) 0);

    static {
        bpa bpaVar = new bpa();
        synchronized (bpa.class) {
            b = bpaVar;
        }
    }
}
