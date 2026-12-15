package defpackage;
public final class lob {
    public static final lob c = new lob(-9223372036854775807L, false);
    public long a;
    public boolean b;

    public lob(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final void a(long j) {
        this.a = my6.r(this.a, j);
    }

    public final void b(boolean z) {
        long j;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        a(j);
    }

    public final void c(float f) {
        a(Float.floatToIntBits(f));
    }
}
