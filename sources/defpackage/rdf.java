package defpackage;
public abstract class rdf {
    public static byte a(long j) {
        boolean z;
        if ((j >> 8) == 0) {
            z = true;
        } else {
            z = false;
        }
        o7f.d(j, "out of range: %s", z);
        return (byte) j;
    }
}
