package defpackage;
public final class hkb implements Comparable {
    public final long a;
    public final byte[] b;

    public hkb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((hkb) obj).a);
    }
}
