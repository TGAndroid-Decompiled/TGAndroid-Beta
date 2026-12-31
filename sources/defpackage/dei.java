package defpackage;
public abstract class dei {
    public static byte a(long j) {
        boolean z;
        if ((j >> 8) == 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.d(j, "out of range: %s", z);
        return (byte) j;
    }
}
