package defpackage;
public final class a94 {
    public final int a;
    public final long b;

    public a94(long j, int i, long j2) {
        this.a = i;
        this.b = j2;
    }

    public final int hashCode() {
        long j = this.b;
        return (int) (j ^ (j >>> 32));
    }
}
