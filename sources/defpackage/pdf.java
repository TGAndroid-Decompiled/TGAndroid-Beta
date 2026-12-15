package defpackage;
public abstract class pdf {
    public static byte a(long j) {
        boolean z;
        if ((j >> 8) == 0) {
            z = true;
        } else {
            z = false;
        }
        m7f.d(j, "out of range: %s", z);
        return (byte) j;
    }
}
