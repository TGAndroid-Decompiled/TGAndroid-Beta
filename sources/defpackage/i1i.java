package defpackage;
public abstract class i1i {
    public static byte a(long j) {
        boolean z;
        if ((j >> 8) == 0) {
            z = true;
        } else {
            z = false;
        }
        evh.d(j, "out of range: %s", z);
        return (byte) j;
    }
}
