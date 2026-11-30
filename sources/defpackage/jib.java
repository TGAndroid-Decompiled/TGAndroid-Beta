package defpackage;
public final class jib implements Comparable {
    public final long a;
    public final byte[] b;

    public jib(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((jib) obj).a);
    }
}
