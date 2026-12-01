package defpackage;
public abstract class bad {
    public static final int a = 0;

    static {
        bad.class.getClassLoader();
    }
}
