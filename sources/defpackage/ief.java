package defpackage;
public abstract class ief {
    public static int a(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }
}
