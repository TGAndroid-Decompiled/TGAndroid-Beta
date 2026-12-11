package defpackage;
public abstract class jbf {
    public static byte a(long j) {
        boolean z;
        if ((j >> 8) == 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.d(j, "out of range: %s", z);
        return (byte) j;
    }
}
