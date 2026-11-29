package defpackage;
public abstract class raf {
    public static int a(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }
}
