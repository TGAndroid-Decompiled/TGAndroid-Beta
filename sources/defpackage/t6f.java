package defpackage;
public abstract class t6f {
    public static byte a(long j) {
        boolean z;
        if ((j >> 8) == 0) {
            z = true;
        } else {
            z = false;
        }
        u0f.d(j, "out of range: %s", z);
        return (byte) j;
    }
}
