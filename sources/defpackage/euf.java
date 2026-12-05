package defpackage;
public final class euf {
    public static void a(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }

    public static void b(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }
}
