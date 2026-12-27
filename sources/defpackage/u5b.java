package defpackage;
public final class u5b {
    public static final u5b b;
    public final ys4 a = new ys4((byte) 0);

    static {
        u5b u5bVar = new u5b();
        synchronized (u5b.class) {
            b = u5bVar;
        }
    }
}
