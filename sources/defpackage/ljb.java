package defpackage;
public final class ljb implements Comparable {
    public final long a;
    public final byte[] b;

    public ljb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((ljb) obj).a);
    }
}
