package defpackage;
public final class vlb implements Comparable {
    public final long a;
    public final byte[] b;

    public vlb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((vlb) obj).a);
    }
}
