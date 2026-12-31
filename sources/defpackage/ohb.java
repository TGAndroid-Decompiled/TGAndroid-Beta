package defpackage;
public final class ohb implements Comparable {
    public final long a;
    public final byte[] b;

    public ohb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((ohb) obj).a);
    }
}
