package defpackage;
public final class imb {
    public static final imb c = new imb(-9223372036854775807L, false);
    public long a;
    public boolean b;

    public imb(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final void a(long j) {
        this.a = yw6.r(this.a, j);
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
